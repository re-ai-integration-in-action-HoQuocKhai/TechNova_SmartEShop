package com.technova.eshop.controller;

import com.technova.eshop.dto.ApiResponse;
import com.technova.eshop.dto.OrderCreateDTO;
import com.technova.eshop.dto.OrderResponseDTO;
import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.entity.OrderStatus;
import com.technova.eshop.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Controller xử lý Đặt hàng và Quản lý đơn hàng.
 */
@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "6. Orders & Checkout API", description = "Quy trình đặt hàng (Checkout), Quản lý đơn hàng cá nhân")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Khách hàng tạo đơn hàng mới (Checkout & Trừ kho tự động)")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> createOrder(@Valid @RequestBody OrderCreateDTO request) {
        OrderResponseDTO order = orderService.createOrder(request);
        return new ResponseEntity<>(
                ApiResponse.created(order, "Đặt hàng thành công! Cảm ơn bạn đã mua sắm tại TechNova."),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/my-orders")
    @Operation(summary = "Xem danh sách đơn hàng đã mua của người dùng hiện tại (Phân trang)")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponseDTO>>> getMyOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        PageResponse<OrderResponseDTO> response = orderService.getMyOrders(pageable);
        return ResponseEntity.ok(ApiResponse.success(response, "Lấy danh sách đơn hàng thành công!"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem chi tiết một đơn hàng theo ID (Chủ đơn hoặc Manager)")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> getOrderById(@PathVariable Long id) {
        OrderResponseDTO order = orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponse.success(order, "Lấy thông tin đơn hàng thành công!"));
    }

    @PutMapping("/{id}/cancel")
    @Operation(summary = "Hủy đơn hàng đang chờ xử lý (Chuyển CANCELLED & Hoàn kho)")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> cancelOrder(@PathVariable Long id) {
        OrderResponseDTO cancelled = orderService.cancelOrder(id);
        return ResponseEntity.ok(ApiResponse.success(cancelled, "Đã hủy đơn hàng và hoàn trả số lượng tồn kho!"));
    }

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('MANAGER')")
    @Operation(summary = "Quản lý xem toàn bộ danh sách đơn hàng trong hệ thống (CHỈ CHO MANAGER)")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponseDTO>>> getAllOrdersAdmin(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        PageResponse<OrderResponseDTO> response = orderService.getAllOrdersAdmin(pageable);
        return ResponseEntity.ok(ApiResponse.success(response, "Lấy toàn bộ danh sách đơn hàng thành công!"));
    }

    @PutMapping("/admin/{id}/status")
    @PreAuthorize("hasAnyRole('STAFF', 'MANAGER')")
    @Operation(summary = "Cập nhật trạng thái đơn hàng (STAFF hoặc MANAGER)")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {
        OrderResponseDTO updated = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success(updated, "Cập nhật trạng thái đơn hàng thành công!"));
    }
}
