package com.technova.eshop.controller;

import com.technova.eshop.dto.ApiResponse;
import com.technova.eshop.dto.RevenueSummaryDTO;
import com.technova.eshop.dto.TopProductDTO;
import com.technova.eshop.service.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller báo cáo và thống kê doanh thu hệ thống (CHỈ DÀNH CHO MANAGER).
 */
@RestController
@RequestMapping("/api/v1/admin/analytics")
@RequiredArgsConstructor
@PreAuthorize("hasRole('MANAGER')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "5. Admin Analytics & Revenue API", description = "Báo cáo doanh thu & Thống kê kinh doanh (CHỈ DÀNH CHO MANAGER)")
public class AdminAnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/revenue")
    @Operation(summary = "Xem tổng quan doanh thu và số lượng đơn hàng theo trạng thái")
    public ResponseEntity<ApiResponse<RevenueSummaryDTO>> getRevenueSummary() {
        RevenueSummaryDTO summary = analyticsService.getRevenueSummary();
        return ResponseEntity.ok(ApiResponse.success(summary, "Lấy báo cáo doanh thu thành công!"));
    }

    @GetMapping("/top-products")
    @Operation(summary = "Xem top các thiết bị điện tử có doanh số bán chạy nhất")
    public ResponseEntity<ApiResponse<List<TopProductDTO>>> getTopSellingProducts() {
        List<TopProductDTO> topProducts = analyticsService.getTopSellingProducts();
        return ResponseEntity.ok(ApiResponse.success(topProducts, "Lấy danh sách top sản phẩm bán chạy thành công!"));
    }
}
