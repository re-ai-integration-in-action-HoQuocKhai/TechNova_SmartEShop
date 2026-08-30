package com.technova.eshop.service.impl;

import com.technova.eshop.dto.PageResponse;
import com.technova.eshop.dto.ProductRequestDTO;
import com.technova.eshop.dto.ProductResponseDTO;
import com.technova.eshop.entity.Product;
import com.technova.eshop.exception.ResourceNotFoundException;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponseDTO> getAllProducts(String keyword, String category, Pageable pageable) {
        Page<Product> page;

        if (StringUtils.hasText(keyword) && StringUtils.hasText(category)) {
            page = productRepository.searchProductsWithCategory(keyword.trim(), category.trim(), pageable);
        } else if (StringUtils.hasText(keyword)) {
            page = productRepository.searchProducts(keyword.trim(), pageable);
        } else if (StringUtils.hasText(category)) {
            page = productRepository.findByCategoryIgnoreCaseAndActiveTrue(category.trim(), pageable);
        } else {
            page = productRepository.findByActiveTrue(pageable);
        }

        return PageResponse.of(page.map(ProductResponseDTO::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id));
        return ProductResponseDTO.fromEntity(product);
    }

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO request) {
        log.info("Thêm mới sản phẩm: {}", request.getName());

        Product product = Product.builder()
                .name(request.getName().trim())
                .description(request.getDescription())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .category(request.getCategory().toUpperCase().trim())
                .imageUrl(request.getImageUrl())
                .active(request.isActive())
                .build();

        Product saved = productRepository.save(product);
        return ProductResponseDTO.fromEntity(saved);
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO request) {
        log.info("Cập nhật thông tin sản phẩm id: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id));

        product.setName(request.getName().trim());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(request.getCategory().toUpperCase().trim());
        product.setImageUrl(request.getImageUrl());
        product.setActive(request.isActive());

        Product updated = productRepository.save(product);
        return ProductResponseDTO.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        log.info("Xóa (hoặc vô hiệu hóa) sản phẩm id: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id));

        // Soft delete: chuyển active = false
        product.setActive(false);
        productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getLowStockProducts(Integer threshold) {
        int limit = (threshold != null && threshold > 0) ? threshold : 5;
        List<Product> products = productRepository.findByActiveTrueAndStockQuantityLessThanEqual(limit);
        return products.stream()
                .map(ProductResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }
}
