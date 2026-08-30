package com.technova.eshop.service;

import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.dto.ProductRequestDTO;
import com.technova.eshop.dto.ProductResponseDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    PageResponse<ProductResponseDTO> getAllProducts(String keyword, String category, Pageable pageable);
    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO createProduct(ProductRequestDTO request);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO request);
    void deleteProduct(Long id);
    List<ProductResponseDTO> getLowStockProducts(Integer threshold);
    List<String> getAllCategories();
}
