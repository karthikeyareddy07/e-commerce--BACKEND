package com.retail.backend.mapper;

import com.retail.backend.dto.ProductRequestDto;
import com.retail.backend.dto.ProductResponseDto;
import com.retail.backend.entity.RetailProduct;
import com.retail.backend.entity.RetailRating;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDto toDto(RetailProduct product) {
        if (product == null) {
            return null;
        }
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setUuid(product.getUuid());
        dto.setTitle(product.getTitle());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setCategory(product.getCategory());
        dto.setBrand(product.getBrand());
        dto.setMaterial(product.getMaterial());
        dto.setColor(product.getColor());
        dto.setImageUrl(product.getImageUrl());
        dto.setStockQuantity(product.getStockQuantity());
        
        if (product.getRating() != null) {
            RetailRatingDto ratingDto = new RetailRatingDto();
            ratingDto.setRatingValue(product.getRating().getRatingValue());
            ratingDto.setReviewCount(product.getRating().getReviewCount());
            ratingDto.setRatingDistribution(product.getRating().getRatingDistribution());
            ratingDto.setLastReviewed(product.getRating().getLastReviewed());
            dto.setRatingDto(ratingDto);
        }
        return dto;
    }

    public RetailProduct toEntity(ProductRequestDto dto) {
        if (dto == null) {
            return null;
        }
        RetailProduct product = new RetailProduct();
        product.setTitle(dto.getTitle());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setCategory(dto.getCategory());
        product.setBrand(dto.getBrand());
        product.setMaterial(dto.getMaterial());
        product.setColor(dto.getColor());
        product.setImageUrl(dto.getImageUrl());
        product.setStockQuantity(dto.getStockQuantity());
        return product;
    }

    public RetailProduct patchEntity(ProductPatchRequestDto patchDto, RetailProduct existing) {
        if (patchDto == null || existing == null) {
            return existing;
        }
        if (patchDto.getTitle() != null) {
            existing.setTitle(patchDto.getTitle());
        }
        if (patchDto.getPrice() != null) {
            existing.setPrice(patchDto.getPrice());
        }
        if (patchDto.getDescription() != null) {
            existing.setDescription(patchDto.getDescription());
        }
        if (patchDto.getCategory() != null) {
            existing.setCategory(patchDto.getCategory());
        }
        if (patchDto.getBrand() != null) {
            existing.setBrand(patchDto.getBrand());
        }
        if (patchDto.getMaterial() != null) {
            existing.setMaterial(patchDto.getMaterial());
        }
        if (patchDto.getColor() != null) {
            existing.setColor(patchDto.getColor());
        }
        if (patchDto.getImageUrl() != null) {
            existing.setImageUrl(patchDto.getImageUrl());
        }
        if (patchDto.getStockQuantity() != null) {
            existing.setStockQuantity(patchDto.getStockQuantity());
        }
        return existing;
    }
}
