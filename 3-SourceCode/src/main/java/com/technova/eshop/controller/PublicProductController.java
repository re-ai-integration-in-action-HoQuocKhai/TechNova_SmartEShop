package com.technova.eshop.controller;

import com.technova.eshop.dto.ApiResponse;
import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.dto.ProductResponseDTO;
import com.technova.eshop.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller công khai cho phép mọi khách hàng và khách vãng lai duyệt, tìm kiếm sản phẩm.
 */
@RestController
@RequestMapping("/api/v1/public/products")
@RequiredArgsConstructor
@Tag(name = "2. Public Products API", description = "Xem và tìm kiếm sản phẩm (Không yêu cầu đăng nhập)")
public class PublicProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Xem danh sách sản phẩm với phân trang, lọc danh mục và tìm kiếm từ khóa")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponseDTO>>> getAllProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        PageResponse<ProductResponseDTO> response = productService.getAllProducts(keyword, category, pageable);
        return ResponseEntity.ok(ApiResponse.success(response, "Lấy danh sách sản phẩm thành công!"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Xem chi tiết thông số kỹ thuật sản phẩm theo ID")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success(product, "Lấy chi tiết sản phẩm thành công!"));
    }

    @GetMapping("/categories")
    @Operation(summary = "Lấy danh sách các danh mục thiết bị điện tử có sẵn")
    public ResponseEntity<ApiResponse<List<String>>> getAllCategories() {
        List<String> categories = productService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.success(categories, "Lấy danh sách danh mục thành công!"));
    }
}
