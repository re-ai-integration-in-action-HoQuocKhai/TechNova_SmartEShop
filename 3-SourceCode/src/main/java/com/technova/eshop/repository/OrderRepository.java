package com.technova.eshop.repository;

import com.technova.eshop.entity.Order;
import com.technova.eshop.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Repository truy vấn đơn đặt hàng (Orders).
 * 
 * GIẢI PHÁP N+1 QUERY TRIỆT ĐỂ:
 * - Áp dụng @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
 * - Khi nạp chi tiết đơn hàng hoặc danh sách đơn hàng của khách hàng, Hibernate sẽ thực hiện
 *   duy nhất 1 câu SQL LEFT JOIN gom: orders -> users, orders -> order_items -> products.
 * - Loại bỏ hoàn toàn tình trạng bùng nổ hàng trăm sub-queries khi hiển thị danh sách đơn hàng.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    Optional<Order> findById(Long id);

    @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    Optional<Order> findByOrderNumber(String orderNumber);

    @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    Page<Order> findByUserId(Long userId, Pageable pageable);

    @EntityGraph(attributePaths = {"user", "orderItems", "orderItems.product"})
    @Query("SELECT o FROM Order o")
    Page<Order> findAllWithDetails(Pageable pageable);

    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.status <> 'CANCELLED'")
    BigDecimal calculateTotalRevenue();

    @Query("SELECT COUNT(o) FROM Order o WHERE o.status = :status")
    Long countByStatus(@Param("status") OrderStatus status);

    @Query("SELECT COUNT(o) FROM Order o")
    Long countTotalOrders();
}
