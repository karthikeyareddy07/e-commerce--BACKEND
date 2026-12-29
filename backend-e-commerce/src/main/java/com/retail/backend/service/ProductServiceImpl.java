package com.retail.backend.service;

import com.retail.backend.dto.*;
import com.retail.backend.entity.RetailProduct;
import com.retail.backend.mapper.ProductMapper;
import com.retail.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<RetailProduct> products = productRepository.findAll();
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PagedProductResponseDto getProductsPaged(int page, int size, String sortBy, String sortDir) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDir).ascending());
        Page<RetailProduct> productPage = productRepository.findAll(pageable);
        List<ProductResponseDto> dtoList = productPage.getContent().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
        return new PagedProductResponseDto(dtoList, productPage.getNumber(), productPage.getSize(),
                productPage.getTotalElements(), productPage.getTotalPages());
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        RetailProduct product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return productMapper.toDto(product);
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        RetailProduct product = productMapper.toEntity(requestDto);
        // Set default values
        if (product.getStockQuantity() == null) {
            product.setStockQuantity(100);
        }
        if (product.getPrice() == null) {
            product.setPrice(BigDecimal.valueOf(0.01));
        }
        RetailProduct saved = productRepository.save(product);
        return productMapper.toDto(saved);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto) {
        RetailProduct existing = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return productMapper.patchEntity(
                productMapper.toEntity(requestDto), existing);
    }

    @Override
    public ProductResponseDto patchProduct(Long id, ProductPatchRequestDto patchDto) {
        RetailProduct existing = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found with id: " + id));
        return productMapper.patchEntity(patchDto, existing);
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
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByExactTitle(String title) {
        List<RetailProduct> products = productRepository.findByTitleIgnoreCase(title);
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByExactPrice(BigDecimal price) {
        List<RetailProduct> products = productRepository.findByPriceEqual(price);
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchByTitleAndPrice(String title, BigDecimal price) {
        List<RetailProduct> products = productRepository.findByTitleContainingIgnoreCaseAndPrice(
                title, price);
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByCategory(String category) {
        List<RetailProduct> products = productRepository.findByCategoryIgnoreCase(category);
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> filterByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<RetailProduct> products = productRepository.findByPriceBetween(minPrice, maxPrice);
        return products.stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }
}
