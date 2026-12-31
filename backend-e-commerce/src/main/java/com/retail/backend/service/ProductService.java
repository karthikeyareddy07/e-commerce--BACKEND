package com.retail.backend.service;

import com.retail.backend.dto.*;
import com.retail.backend.model.RetailProduct;
import com.retail.backend.model.RetailRating;
import java.math.BigDecimal;
import java.util.List;

/**
 * Business logic contract for retail product management.
 * Extends the basic Fake Store capabilities with enriched features:
 * - Brand, material, color tracking
 * - Stock management
 * - Advanced search and filtering
 * - Product enrichment from external sources
 * - Rating management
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

    PagedProductResponseDto searchPaginatedByCategory(String category, int page, int size, String sortBy, String sortDir);

    List<ProductResponseDto> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    /** Paginated search by partial title */
    PagedProductResponseDto searchPaginatedByTitle(String title, int page, int size, String sortBy, String sortDir);

    /** Get distinct categories (case-insensitive) */
    List<String> getDistinctCategories();

    /** Search products by category with ILIKE filter */
    List<ProductResponseDto> searchByCategoryLike(String category);

    RetailRatingDto getProductRating(Long id);

    ProductResponseDto getProductByUuid(String uuid);

    List<ProductResponseDto> getLowStockProducts(Integer threshold);

    List<ProductResponseDto> filterByBrand(String brand);

    ProductResponseDto updateProductRating(Long id, RetailRatingDto ratingDto);
}
