package com.retail.backend.service;

import com.retail.backend.dto.*;
import com.retail.backend.entity.RetailProduct;

import java.math.BigDecimal;
import java.util.List;

/**
 * Business logic contract for retail product management.
 * Extends the basic Fake Store capabilities with enriched features:
 * - Brand, material, color tracking
 * - Stock management
 * - Advanced search and filtering
 * - Product enrichment from external sources
 */
public interface ProductService {

    List<ProductResponseDto> getAllProducts();

    PagedProductResponseDto getProductsPaged(int page, int size, String sortBy, String sortDir);

    ProductResponseDto getProductById(Long id);

    ProductResponseDto createProduct(ProductRequestDto requestDto);

    ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto);

    ProductResponseDto patchProduct(Long id, ProductPatchRequestDto patchDto);

    void deleteProduct(Long id);

    List<ProductResponseDto> searchByPartialTitle(String title);

    List<ProductResponseDto> searchByExactTitle(String title);

    List<ProductResponseDto> searchByExactPrice(BigDecimal price);

    List<ProductResponseDto> searchByTitleAndPrice(String title, BigDecimal price);

    List<ProductResponseDto> filterByCategory(String category);

    List<ProductResponseDto> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
}
