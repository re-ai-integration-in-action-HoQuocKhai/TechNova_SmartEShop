package com.technova.eshop.controller;

import com.technova.eshop.dto.ApiResponse;
import com.technova.eshop.dto.ProductRequestDTO;
import com.technova.eshop.dto.ProductResponseDTO;
import com.technova.eshop.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller quản lý sản phẩm dành riêng cho Nhân viên kho (STAFF) và Quản lý (MANAGER).
 */
@RestController
@RequestMapping("/api/v1/admin/products")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('STAFF', 'MANAGER')")
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "3. Admin Products Management API", description = "Quản lý sản phẩm & Kho hàng (Yêu cầu quyền STAFF hoặc MANAGER)")
public class AdminProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Thêm mới thiết bị điện tử vào kho")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> createProduct(@Valid @RequestBody ProductRequestDTO request) {
        ProductResponseDTO created = productService.createProduct(request);
        return new ResponseEntity<>(
                ApiResponse.created(created, "Thêm mới sản phẩm vào hệ thống thành công!"),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật thông tin, giá bán và số lượng tồn kho sản phẩm")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO request
    ) {
        ProductResponseDTO updated = productService.updateProduct(id, request);
        return ResponseEntity.ok(ApiResponse.success(updated, "Cập nhật sản phẩm thành công!"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xóa (hoặc ngừng kinh doanh) sản phẩm theo ID")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Đã ngừng kinh doanh sản phẩm thành công!"));
    }

    @GetMapping("/low-stock")
    @Operation(summary = "Quét danh sách các sản phẩm sắp hết hàng trong kho (Tồn kho <= threshold)")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getLowStockProducts(
            @RequestParam(defaultValue = "5") Integer threshold
    ) {
        List<ProductResponseDTO> lowStock = productService.getLowStockProducts(threshold);
        return ResponseEntity.ok(ApiResponse.success(lowStock, "Quét danh sách hàng sắp hết thành công!"));
    }
}
