package com.retail.backend.service;

import com.retail.backend.config.BuildablePageable;
import com.retail.backend.dto.*;
import com.retail.backend.model.ProductMapper;
import com.retail.backend.model.RetailProduct;
import com.retail.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<RetailProduct> products = productRepository.findAll();
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PagedProductResponseDto getProductsPaged(int page, int size, String sortBy, String sortDir) {
        Pageable pageable = BuildablePageable.of(page, size, sortBy, sortDir);
        Page<RetailProduct> productPage = productRepository.findAll(pageable);
        List<ProductResponseDto> dtoList = productPage.getContent().stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
        return new PagedProductResponseDto(dtoList, productPage.getNumber(), productPage.getSize(),
                productPage.getTotalElements(), productPage.getTotalPages());
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return ProductMapper.toDto(product);
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        RetailProduct product = ProductMapper.toEntity(requestDto);
        // Set default values
        if (product.getStockQuantity() == null) {
            product.setStockQuantity(100);
        }
        if (product.getPrice() == null) {
            product.setPrice(BigDecimal.valueOf(0.01));
        }
        RetailProduct saved = productRepository.save(product);
        return ProductMapper.toDto(saved);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto) {
        RetailProduct existing = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));

        // Update all fields from requestDto
        existing.setTitle(requestDto.title());
        existing.setPrice(requestDto.price());
        existing.setDescription(requestDto.description());
        existing.setCategory(requestDto.category());
        existing.setBrand(requestDto.brand());
        existing.setMaterial(requestDto.material());
        existing.setColor(requestDto.color());
        existing.setImageUrl(requestDto.image());
        existing.setWeightKg(requestDto.weightKg() != null ? requestDto.weightKg().doubleValue() : null);
        existing.setStockQuantity(requestDto.stockQuantity());
        existing.setRating(ProductMapper.toEntity(requestDto.rating()));

        RetailProduct saved = productRepository.save(existing);
        return ProductMapper.toDto(saved);
    }

    @Override
    public ProductResponseDto patchProduct(Long id, ProductPatchRequestDto patchDto) {
        RetailProduct existing = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return ProductMapper.patchEntity(patchDto, existing);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new NoSuchElementException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public List<ProductResponseDto> searchByPartialTitle(String title) {
        List<RetailProduct> products = productRepository.findByTitleContainingIgnoreCase(title);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByExactTitle(String title) {
        List<RetailProduct> products = productRepository.findByTitleIgnoreCase(title);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByExactPrice(BigDecimal price) {
        List<RetailProduct> products = productRepository.findByPrice(price);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByTitleAndPrice(String title, BigDecimal price) {
        List<RetailProduct> products = productRepository.findByTitleContainingIgnoreCaseAndPrice(
                title, price);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByCategory(String category) {
        List<RetailProduct> products = productRepository.findByCategoryIgnoreCase(category);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByBrand(String brand) {
        List<RetailProduct> products = productRepository.findByBrandIgnoreCase(brand);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<RetailProduct> products = productRepository.findByPriceBetween(minPrice, maxPrice);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PagedProductResponseDto searchPaginatedByTitle(String title, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = BuildablePageable.of(page, size, sortBy, sortDir);
        Page<RetailProduct> productPage = productRepository.findByTitleContainingIgnoreCase(title, pageable);
        return toPagedResponse(productPage);
    }

    @Override
    public PagedProductResponseDto searchPaginatedByCategory(String category, int page, int size, String sortBy, String sortDir) {
        Pageable pageable = BuildablePageable.of(page, size, sortBy, sortDir);
        return toPagedResponse(productRepository.findByCategoryIgnoreCase(category, pageable));
    }

    private PagedProductResponseDto toPagedResponse(Page<RetailProduct> productPage) {
        List<ProductResponseDto> dtoList = productPage.getContent().stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
        return new PagedProductResponseDto(dtoList, productPage.getNumber(), productPage.getSize(),
                productPage.getTotalElements(), productPage.getTotalPages());
    }

    @Override
    public List<String> getDistinctCategories() {
        return productRepository.findDistinctCategories();
    }

    @Override
    public List<ProductResponseDto> searchByCategoryLike(String category) {
        List<RetailProduct> products = productRepository.findByCategoryContainingIgnoreCase(category);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public RetailRatingDto getProductRating(Long id) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return ProductMapper.toDtoRating(product.getRating());
    }

    @Override
    public ProductResponseDto getProductByUuid(String uuid) {
        RetailProduct product = productRepository.findByUuid(uuid)
                .orElseThrow(() -> new NoSuchElementException("Product not found with uuid: " + uuid));
        return ProductMapper.toDto(product);
    }

    @Override
    public List<ProductResponseDto> getLowStockProducts(Integer threshold) {
        List<RetailProduct> products = productRepository.findByStockQuantityLessThanEqual(threshold);
        return products.stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto updateProductRating(Long id, RetailRatingDto ratingDto) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        product.setRating(ProductMapper.toEntity(ratingDto));
        return ProductMapper.toDto(productRepository.save(product));
    }
}
