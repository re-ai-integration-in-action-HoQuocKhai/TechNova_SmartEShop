package com.technova.eshop;

import com.technova.eshop.dto.ProductRequestDTO;
import com.technova.eshop.dto.ProductResponseDTO;
import com.technova.eshop.entity.Product;
import com.technova.eshop.exception.ResourceNotFoundException;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product sampleProduct;

    @BeforeEach
    void setUp() {
        sampleProduct = Product.builder()
                .id(1L)
                .name("iPhone 15 Pro Max")
                .description("Flagship Apple")
                .price(new BigDecimal("29990000"))
                .stockQuantity(10)
                .category("PHONE")
                .active(true)
                .build();
    }

    @Test
    @DisplayName("Lấy chi tiết sản phẩm theo ID thành công")
    void testGetProductById_Success() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(sampleProduct));

        ProductResponseDTO result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("iPhone 15 Pro Max", result.getName());
        assertEquals(new BigDecimal("29990000"), result.getPrice());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Ném ResourceNotFoundException khi không tìm thấy sản phẩm")
    void testGetProductById_NotFound() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productService.getProductById(999L));
        verify(productRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Thêm mới sản phẩm vào kho thành công")
    void testCreateProduct_Success() {
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("MacBook Pro M3")
                .description("Laptop Apple")
                .price(new BigDecimal("49990000"))
                .stockQuantity(15)
                .category("LAPTOP")
                .active(true)
                .build();

        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> {
            Product p = invocation.getArgument(0);
            p.setId(2L);
            return p;
        });

        ProductResponseDTO result = productService.createProduct(request);

        assertNotNull(result);
        assertEquals("MacBook Pro M3", result.getName());
        assertEquals(15, result.getStockQuantity());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("Quét danh sách sản phẩm sắp hết hàng thành công")
    void testGetLowStockProducts() {
        when(productRepository.findByActiveTrueAndStockQuantityLessThanEqual(5))
                .thenReturn(List.of(sampleProduct));

        List<ProductResponseDTO> results = productService.getLowStockProducts(5);

        assertNotNull(results);
        assertEquals(1, results.size());
        verify(productRepository, times(1)).findByActiveTrueAndStockQuantityLessThanEqual(5);
    }
}
