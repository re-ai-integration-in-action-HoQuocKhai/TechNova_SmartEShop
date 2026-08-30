package com.technova.eshop.service.impl;

import com.technova.eshop.dto.RevenueSummaryDTO;
import com.technova.eshop.dto.TopProductDTO;
import com.technova.eshop.entity.OrderStatus;
import com.technova.eshop.repository.OrderItemRepository;
import com.technova.eshop.repository.OrderRepository;
import com.technova.eshop.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    @Transactional(readOnly = true)
    public RevenueSummaryDTO getRevenueSummary() {
        log.info("Manager truy vấn thống kê doanh thu và đơn hàng...");

        BigDecimal totalRevenue = orderRepository.calculateTotalRevenue();
        long totalOrders = orderRepository.countTotalOrders();
        long pending = orderRepository.countByStatus(OrderStatus.PENDING);
        long processing = orderRepository.countByStatus(OrderStatus.PROCESSING);
        long shipped = orderRepository.countByStatus(OrderStatus.SHIPPED);
        long delivered = orderRepository.countByStatus(OrderStatus.DELIVERED);
        long cancelled = orderRepository.countByStatus(OrderStatus.CANCELLED);

        return RevenueSummaryDTO.builder()
                .totalRevenue(totalRevenue)
                .totalOrders(totalOrders)
                .pendingOrders(pending)
                .processingOrders(processing)
                .shippedOrders(shipped)
                .deliveredOrders(delivered)
                .cancelledOrders(cancelled)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TopProductDTO> getTopSellingProducts() {
        log.info("Manager truy vấn top các sản phẩm bán chạy nhất...");

        List<Object[]> rawResults = orderItemRepository.findTopSellingProducts();
        List<TopProductDTO> results = new ArrayList<>();

        for (Object[] row : rawResults) {
            Long productId = (Long) row[0];
            String productName = (String) row[1];
            Long totalQty = ((Number) row[2]).longValue();
            BigDecimal totalRev = (BigDecimal) row[3];

            results.add(TopProductDTO.builder()
                    .productId(productId)
                    .productName(productName)
                    .totalQuantitySold(totalQty)
                    .totalRevenueGenerated(totalRev)
                    .build());
        }

        return results;
    }
}
