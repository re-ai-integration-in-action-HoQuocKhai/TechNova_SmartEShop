package com.technova.eshop.service.impl;

import com.technova.eshop.dto.OrderCreateDTO;
import com.technova.eshop.dto.OrderItemDTO;
import com.technova.eshop.dto.OrderResponseDTO;
import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.entity.*;
import com.technova.eshop.exception.BadRequestException;
import com.technova.eshop.exception.InsufficientStockException;
import com.technova.eshop.exception.ResourceNotFoundException;
import com.technova.eshop.repository.OrderRepository;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.repository.UserRepository;
import com.technova.eshop.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderResponseDTO createOrder(OrderCreateDTO request) {
        User currentUser = getCurrentAuthenticatedUser();
        log.info("Bắt đầu xử lý tạo đơn hàng cho user: {}", currentUser.getUsername());

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BadRequestException("Đơn hàng phải có ít nhất 1 sản phẩm!");
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        String orderNumber = generateUniqueOrderNumber();

        Order order = Order.builder()
                .orderNumber(orderNumber)
                .user(currentUser)
                .status(OrderStatus.PENDING)
                .shippingAddress(request.getShippingAddress().trim())
                .paymentMethod(request.getPaymentMethod().toUpperCase().trim())
                .totalAmount(BigDecimal.ZERO)
                .build();

        for (OrderItemDTO itemDto : request.getItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + itemDto.getProductId()));

            if (!product.isActive()) {
                throw new BadRequestException("Sản phẩm '" + product.getName() + "' hiện đang ngừng kinh doanh!");
            }

            // 1. Kiểm tra tồn kho
            if (product.getStockQuantity() < itemDto.getQuantity()) {
                throw new InsufficientStockException(String.format(
                        "Sản phẩm '%s' không đủ số lượng tồn kho! (Còn lại: %d, Yêu cầu: %d)",
                        product.getName(), product.getStockQuantity(), itemDto.getQuantity()
                ));
            }

            // 2. Trừ kho tự động
            product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());
            productRepository.save(product);

            // 3. Tính toán Snapshot Price & Subtotal
            BigDecimal itemSubtotal = product.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity()));
            totalAmount = totalAmount.add(itemSubtotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemDto.getQuantity())
                    .priceAtPurchase(product.getPrice()) // Lưu giá tại thời điểm mua
                    .subtotal(itemSubtotal)
                    .build();

            order.addOrderItem(orderItem);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);

        log.info("Tạo đơn hàng thành công: orderNumber={}, totalAmount={}", savedOrder.getOrderNumber(), savedOrder.getTotalAmount());
        return OrderResponseDTO.fromEntity(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrderResponseDTO> getMyOrders(Pageable pageable) {
        User currentUser = getCurrentAuthenticatedUser();
        // Nạp kèm User + OrderItems + Product qua @EntityGraph chỉ với 1 SQL duy nhất
        Page<Order> orders = orderRepository.findByUserId(currentUser.getId(), pageable);
        return PageResponse.of(orders.map(OrderResponseDTO::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long id) {
        User currentUser = getCurrentAuthenticatedUser();

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng với id = " + id));

        boolean isManager = currentUser.getRoles().stream()
                .anyMatch(r -> r.getName() == RoleName.ROLE_MANAGER);

        if (!order.getUser().getId().equals(currentUser.getId()) && !isManager) {
            throw new AccessDeniedException("Bạn không có quyền xem thông tin đơn hàng này!");
        }

        return OrderResponseDTO.fromEntity(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderResponseDTO cancelOrder(Long id) {
        User currentUser = getCurrentAuthenticatedUser();

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng với id = " + id));

        boolean isManager = currentUser.getRoles().stream()
                .anyMatch(r -> r.getName() == RoleName.ROLE_MANAGER);

        if (!order.getUser().getId().equals(currentUser.getId()) && !isManager) {
            throw new AccessDeniedException("Bạn không có quyền hủy đơn hàng này!");
        }

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BadRequestException("Chỉ có thể hủy đơn hàng khi đang ở trạng thái PENDING!");
        }

        order.setStatus(OrderStatus.CANCELLED);

        // Hoàn lại số lượng tồn kho cho các sản phẩm trong đơn
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            if (product != null) {
                product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
                productRepository.save(product);
            }
        }

        Order updatedOrder = orderRepository.save(order);
        log.info("Đã hủy đơn hàng thành công và hoàn trả kho: id={}, orderNumber={}", id, updatedOrder.getOrderNumber());

        return OrderResponseDTO.fromEntity(updatedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrderResponseDTO> getAllOrdersAdmin(Pageable pageable) {
        Page<Order> orders = orderRepository.findAllWithDetails(pageable);
        return PageResponse.of(orders.map(OrderResponseDTO::fromEntity));
    }

    @Override
    @Transactional
    public OrderResponseDTO updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng với id = " + id));

        order.setStatus(status);
        Order saved = orderRepository.save(order);
        return OrderResponseDTO.fromEntity(saved);
    }

    private User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BadRequestException("Yêu cầu đăng nhập trước khi thực hiện!");
        }
        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy thông tin tài khoản hiện tại!"));
    }

    private String generateUniqueOrderNumber() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int randomDigits = 1000 + new Random().nextInt(9000);
        return "TN-" + timestamp + "-" + randomDigits;
    }
}
