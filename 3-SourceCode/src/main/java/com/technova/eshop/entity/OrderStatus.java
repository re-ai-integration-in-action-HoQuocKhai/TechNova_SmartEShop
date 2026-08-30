package com.technova.eshop.entity;

/**
 * Trạng thái vòng đời của đơn đặt hàng trong hệ thống TechNova.
 */
public enum OrderStatus {
    PENDING,       // Chờ xác nhận
    PROCESSING,    // Đang đóng gói / chuẩn bị hàng
    SHIPPED,       // Đã giao cho đơn vị vận chuyển
    DELIVERED,     // Giao hàng thành công
    CANCELLED      // Đơn hàng đã bị hủy
}
