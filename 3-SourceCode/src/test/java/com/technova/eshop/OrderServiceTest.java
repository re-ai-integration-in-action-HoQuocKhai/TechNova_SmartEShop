package com.technova.eshop;

import com.technova.eshop.dto.OrderCreateDTO;
import com.technova.eshop.dto.OrderItemDTO;
import com.technova.eshop.dto.OrderResponseDTO;
import com.technova.eshop.entity.*;
import com.technova.eshop.exception.InsufficientStockException;
import com.technova.eshop.repository.OrderRepository;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.repository.UserRepository;
import com.technova.eshop.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private SecurityContext securityContext;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private OrderServiceImpl orderService;

    private User sampleUser;
    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        Role customerRole = new Role(1L, RoleName.ROLE_CUSTOMER, "Customer");
        sampleUser = User.builder()
                .id(10L)
                .username("testcustomer")
                .email("test@gmail.com")
                .fullName("Test Customer")
                .roles(Set.of(customerRole))
                .build();

        sampleProduct = Product.builder()
                .id(1L)
                .name("Tai nghe Sony WH-1000XM5")
                .price(new BigDecimal("7990000"))
                .stockQuantity(10)
                .active(true)
                .build();

        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    @DisplayName("Đặt hàng thành công: Kiểm tra trừ kho tự động và lưu snapshot price")
    void testCreateOrder_Success_DeductsStock() {
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.isAuthenticated()).thenReturn(true);
        when(authentication.getName()).thenReturn("testcustomer");
        when(userRepository.findByUsername("testcustomer")).thenReturn(Optional.of(sampleUser));
        when(productRepository.findById(1L)).thenReturn(Optional.of(sampleProduct));

        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order o = invocation.getArgument(0);
            o.setId(100L);
            return o;
        });

        OrderCreateDTO request = OrderCreateDTO.builder()
                .items(List.of(new OrderItemDTO(1L, 2)))
                .shippingAddress("123 Đường Lê Lợi, Q1, HCM")
                .paymentMethod("COD")
                .build();

        OrderResponseDTO response = orderService.createOrder(request);

        assertNotNull(response);
        assertEquals(new BigDecimal("15980000"), response.getTotalAmount());
        assertEquals(OrderStatus.PENDING, response.getStatus());

        // Kiểm tra số lượng kho bị trừ từ 10 xuống 8
        assertEquals(8, sampleProduct.getStockQuantity());
        verify(productRepository, times(1)).save(sampleProduct);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    @DisplayName("Ném InsufficientStockException khi số lượng đặt mua vượt quá tồn kho")
    void testCreateOrder_InsufficientStock_ThrowsException() {
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.isAuthenticated()).thenReturn(true);
        when(authentication.getName()).thenReturn("testcustomer");
        when(userRepository.findByUsername("testcustomer")).thenReturn(Optional.of(sampleUser));
        when(productRepository.findById(1L)).thenReturn(Optional.of(sampleProduct));

        OrderCreateDTO request = OrderCreateDTO.builder()
                .items(List.of(new OrderItemDTO(1L, 50))) // Tồn kho chỉ có 10 nhưng đòi mua 50
                .shippingAddress("123 Lê Lợi")
                .paymentMethod("COD")
                .build();

        assertThrows(InsufficientStockException.class, () -> orderService.createOrder(request));
        verify(orderRepository, never()).save(any(Order.class));
    }
}
