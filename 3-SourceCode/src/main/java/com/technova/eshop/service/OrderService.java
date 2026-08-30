package com.technova.eshop.service;

import com.technova.eshop.dto.OrderCreateDTO;
import com.technova.eshop.dto.OrderResponseDTO;
import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.entity.OrderStatus;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponseDTO createOrder(OrderCreateDTO request);
    PageResponse<OrderResponseDTO> getMyOrders(Pageable pageable);
    OrderResponseDTO getOrderById(Long id);
    OrderResponseDTO cancelOrder(Long id);
    PageResponse<OrderResponseDTO> getAllOrdersAdmin(Pageable pageable);
    OrderResponseDTO updateOrderStatus(Long id, OrderStatus status);
}
