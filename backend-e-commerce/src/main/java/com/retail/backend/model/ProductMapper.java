package com.retail.backend.model;

import com.retail.backend.dto.ProductRequestDto;
import com.retail.backend.dto.ProductResponseDto;
import com.retail.backend.dto.ProductPatchRequestDto;
import com.retail.backend.dto.RetailRatingDto;

/**
 * Mapper for converting between RetailProduct entity and API DTOs.
 */
public class ProductMapper {

    public static ProductResponseDto toDto(RetailProduct entity) {
        if (entity == null) {
            return null;
        }
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(entity.getId());
        dto.setUuid(entity.getUuid());
        dto.setTitle(entity.getTitle());
        dto.setPrice(entity.getPrice());
        dto.setDescription(entity.getDescription());
        dto.setCategory(entity.getCategory());
        dto.setBrand(entity.getBrand());
        dto.setMaterial(entity.getMaterial());
        dto.setColor(entity.getColor());
        dto.setImageUrl(entity.getImageUrl());
        dto.setStockQuantity(entity.getStockQuantity());
        dto.setRatingDto(toDtoRating(entity.getRating()));
        return dto;
    }

    public static RetailProduct toEntity(ProductRequestDto requestDto) {
        if (requestDto == null) {
            return null;
        }
        RetailProduct entity = new RetailProduct();
        // id is auto-generated
        entity.setTitle(requestDto.title());
        entity.setPrice(requestDto.price());
        entity.setDescription(requestDto.description());
        entity.setCategory(requestDto.category());
        entity.setBrand(requestDto.brand());
        entity.setMaterial(requestDto.material());
        entity.setColor(requestDto.color());
        entity.setImageUrl(requestDto.image());
        entity.setWeightKg(requestDto.weightKg() != null ? requestDto.weightKg().doubleValue() : null);
        entity.setStockQuantity(requestDto.stockQuantity());
        entity.setRating(toEntity(requestDto.rating()));
        return entity;
    }

    public static ProductResponseDto patchEntity(ProductPatchRequestDto patchDto, RetailProduct existing) {
        if (patchDto == null || existing == null) {
            return toDto(existing);
        }
        if (patchDto.getTitle() != null) existing.setTitle(patchDto.getTitle());
        if (patchDto.getPrice() != null) existing.setPrice(patchDto.getPrice());
        if (patchDto.getDescription() != null) existing.setDescription(patchDto.getDescription());
        if (patchDto.getCategory() != null) existing.setCategory(patchDto.getCategory());
        if (patchDto.getBrand() != null) existing.setBrand(patchDto.getBrand());
        if (patchDto.getMaterial() != null) existing.setMaterial(patchDto.getMaterial());
        if (patchDto.getColor() != null) existing.setColor(patchDto.getColor());
        if (patchDto.getImageUrl() != null) existing.setImageUrl(patchDto.getImageUrl());
        if (patchDto.getStockQuantity() != null) existing.setStockQuantity(patchDto.getStockQuantity());
        return toDto(existing);
    }

    public static RetailRatingDto toDtoRating(RetailRating entity) {
        if (entity == null) {
            return null;
        }
        return new RetailRatingDto(entity.getRate(), entity.getCount(), null, null);
    }

    public static RetailRating toEntity(RetailRatingDto dto) {
        if (dto == null) {
            return null;
        }
        return new RetailRating(dto.getRatingValue(), dto.getReviewCount());
    }
}