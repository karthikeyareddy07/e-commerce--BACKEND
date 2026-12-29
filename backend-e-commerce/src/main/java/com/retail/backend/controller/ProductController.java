package com.retail.backend.controller;

import com.retail.backend.dto.*;
import com.retail.backend.entity.RetailProduct;
import com.retail.backend.mapper.ProductMapper;
import com.retail.backend.repository.ProductRepository;
import com.retail.backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<PagedProductResponseDto> getAllProductsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDir).ascending());
        Page<RetailProduct> productPage = productRepository.findAll(pageable);
        List<ProductResponseDto> dtoList = productPage.getContent().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
        PagedProductResponseDto pagedDto = new PagedProductResponseDto(
                dtoList, productPage.getNumber(), productPage.getSize(),
                productPage.getTotalElements(), productPage.getTotalPages());
        return ResponseEntity.ok(pagedDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto requestDto) {
        ProductResponseDto created = productService.createProduct(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto requestDto) {
        return productService.updateProduct(id, requestDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDto> patchProduct(@PathVariable Long id, @Valid @RequestBody ProductPatchRequestDto patchDto) {
        return productService.patchProduct(id, patchDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/partial-title")
    public ResponseEntity<List<ProductResponseDto>> searchByPartialTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(productService.searchByPartialTitle(title));
    }

    @GetMapping("/search/exact-title")
    public ResponseEntity<List<ProductResponseDto>> searchByExactTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(productService.searchByExactTitle(title));
    }

    @GetMapping("/search/exact-price")
    public ResponseEntity<List<ProductResponseDto>> searchByExactPrice(
            @RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.searchByExactPrice(price));
    }

    @GetMapping("/search/title-and-price")
    public ResponseEntity<List<ProductResponseDto>> searchByTitleAndPrice(
            @RequestParam String title,
            @RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.searchByTitleAndPrice(title, price));
    }

    @GetMapping("/filter/category")
    public ResponseEntity<List<ProductResponseDto>> filterByCategory(
            @RequestParam String category) {
        return ResponseEntity.ok(productService.filterByCategory(category));
    }

    @GetMapping("/filter/price-range")
    public ResponseEntity<List<ProductResponseDto>> filterByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        return ResponseEntity.ok(productService.filterByPriceRange(minPrice, maxPrice));
    }

    @GetMapping("/{id}/rating")
    public ResponseEntity<RetailRatingDto> getProductRating(@PathVariable Long id) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        RetailRatingDto ratingDto = new RetailRatingDto(
                product.getRating().getRatingValue(),
                product.getRating().getReviewCount(),
                product.getRating().getRatingDistribution(),
                product.getRating().getLastReviewed());
        return ResponseEntity.ok(ratingDto);
    }

    @PostMapping("/{id}/rating")
    public ResponseEntity<RetailRatingDto> updateProductRating(
            @PathVariable Long id,
            @Valid @RequestBody RetailRatingDto ratingDto) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        // Update rating fields
        // Rating update logic would go here
        return ResponseEntity.ok(ratingDto);
    }

    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<ProductResponseDto> getProductByUuid(@PathVariable String uuid) {
        return productRepository.findByUuid(uuid)
                .map(product -> ResponseEntity.ok(productMapper.toDto(product)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<ProductResponseDto>> getProductsByBrand(
            @PathVariable String brand) {
        return ResponseEntity.ok(productService.filterByBrand(brand));
    }

    @GetMapping("/stock/low")
    public ResponseEntity<List<ProductResponseDto>> getLowStockProducts(
            @RequestParam(defaultValue = "10") int threshold) {
        return ResponseEntity.ok(productService.getLowStockProducts(threshold));
    }
}