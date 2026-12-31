package com.retail.backend.controller;

import com.retail.backend.config.BuildablePageable;
import com.retail.backend.dto.*;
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

import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Tag(name = "Products", description = "API endpoints for managing e-commerce products")
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Operation(summary = "Get all products with pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of products",
                    content = @Content(schema = @Schema(implementation = PagedProductResponseDto.class)))
    })
    @GetMapping
    public ResponseEntity<PagedProductResponseDto> getAllProductsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(productService.getProductsPaged(page, size, sortBy, sortDir));
    }

    @Operation(summary = "Get product by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved product",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        ProductResponseDto product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @Operation(summary = "Create a new product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid product data")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto requestDto) {
        ProductResponseDto created = productService.createProduct(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Update a product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "400", description = "Invalid product data")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto requestDto) {
        ProductResponseDto updated = productService.updateProduct(id, requestDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Patch a product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product patched successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "400", description = "Invalid patch data")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponseDto> patchProduct(@PathVariable Long id, @Valid @RequestBody ProductPatchRequestDto patchDto) {
        ProductResponseDto patched = productService.patchProduct(id, patchDto);
        return ResponseEntity.ok(patched);
    }

    @Operation(summary = "Delete a product")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product deleted successfully")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Search products by partial title")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/partial-title")
    public ResponseEntity<List<ProductResponseDto>> searchByPartialTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(productService.searchByPartialTitle(title));
    }

    @Operation(summary = "Search products by exact title")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/exact-title")
    public ResponseEntity<List<ProductResponseDto>> searchByExactTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(productService.searchByExactTitle(title));
    }

    @Operation(summary = "Search products by exact price")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/exact-price")
    public ResponseEntity<List<ProductResponseDto>> searchByExactPrice(
            @RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.searchByExactPrice(price));
    }

    @Operation(summary = "Search products by title and price")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/title-and-price")
    public ResponseEntity<List<ProductResponseDto>> searchByTitleAndPrice(
            @RequestParam String title,
            @RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.searchByTitleAndPrice(title, price));
    }

    @Operation(summary = "Filter products by category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully filtered products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/filter/category")
    public ResponseEntity<List<ProductResponseDto>> filterByCategory(
            @RequestParam String category) {
        return ResponseEntity.ok(productService.filterByCategory(category));
    }

    @Operation(summary = "Filter products by price range")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully filtered products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/filter/price-range")
    public ResponseEntity<List<ProductResponseDto>> filterByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        return ResponseEntity.ok(productService.filterByPriceRange(minPrice, maxPrice));
    }

    @Operation(summary = "Get product rating")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved rating",
                    content = @Content(schema = @Schema(implementation = RetailRatingDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/{id}/rating")
    public ResponseEntity<RetailRatingDto> getProductRating(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductRating(id));
    }

    @Operation(summary = "Update product rating")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated rating",
                    content = @Content(schema = @Schema(implementation = RetailRatingDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "400", description = "Invalid rating data")
    })
    @PostMapping("/{id}/rating")
    public ResponseEntity<RetailRatingDto> updateProductRating(
            @PathVariable Long id,
            @Valid @RequestBody RetailRatingDto ratingDto) {
        ProductResponseDto updatedProduct = productService.updateProductRating(id, ratingDto);
        return ResponseEntity.ok(updatedProduct.getRatingDto());
    }

    @Operation(summary = "Get product by UUID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved product",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<ProductResponseDto> getProductByUuid(@PathVariable String uuid) {
        try {
            ProductResponseDto product = productService.getProductByUuid(uuid);
            return ResponseEntity.ok(product);
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Get products by brand")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<ProductResponseDto>> getProductsByBrand(
            @PathVariable String brand) {
        return ResponseEntity.ok(productService.filterByBrand(brand));
    }

    @Operation(summary = "Get low stock products")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved low stock products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/stock/low")
    public ResponseEntity<List<ProductResponseDto>> getLowStockProducts(
            @RequestParam(defaultValue = "10") int threshold) {
        return ResponseEntity.ok(productService.getLowStockProducts(threshold));
    }

    @Operation(summary = "Search products by title with pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/title-paginated")
    public ResponseEntity<PagedProductResponseDto> searchPaginatedByTitle(
            @RequestParam String title,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(productService.searchPaginatedByTitle(title, page, size, sortBy, sortDir));
    }

    @Operation(summary = "Search products by category with pagination")
    @GetMapping("/search/category/page")
    public ResponseEntity<PagedProductResponseDto> searchPaginatedByCategory(
            @RequestParam String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(productService.searchPaginatedByCategory(category, page, size, sortBy, sortDir));
    }

    @Operation(summary = "Get distinct product categories")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved distinct categories",
                    content = @Content(schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/categories/distinct")
    public ResponseEntity<List<String>> getDistinctCategories() {
        return ResponseEntity.ok(productService.getDistinctCategories());
    }

    @Operation(summary = "Search products by category like")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully searched products",
                    content = @Content(schema = @Schema(implementation = ProductResponseDto.class)))
    })
    @GetMapping("/search/category-like")
    public ResponseEntity<List<ProductResponseDto>> searchByCategoryLike(
            @RequestParam String category) {
        return ResponseEntity.ok(productService.searchByCategoryLike(category));
    }
}
