package com.retail.backend.mapper;

import com.retail.backend.dto.ProductPatchRequestDto;
import com.retail.backend.dto.ProductRequestDto;
import com.retail.backend.dto.ProductResponseDto;
import com.retail.backend.dto.RetailRatingDto;
import com.retail.backend.entity.RetailProduct;
import com.retail.backend.entity.RetailRating;
import org.springframework.stereotype.Component;

/**
 * Converts between JPA entities and API DTOs.
 */
@Component
public class ProductMapper {

    public RetailProduct toEntity(ProductRequestDto dto) {
        RetailRating rating = new RetailRating(
            dto.rating().ratingValue(),
            dto.rating().reviewCount(),
            dto.rating().ratingDistribution(),
            dto.rating().lastReviewed()
        );
        return new RetailProduct(
            dto.uuid(),
            dto.title().trim(),
            dto.brand().trim(),
            dto.material().trim(),
            dto.color().trim(),
            dto.weightKg(),
            dto.price(),
            dto.description().trim(),
            dto.category().trim(),
            dto.image().trim(),
            rating,
            dto.stockQuantity()
        );
    }

    public ProductResponseDto toDto(RetailProduct product) {
        RetailRatingDto ratingDto = null;
        if (product.getRating() != null) {
            ratingDto = new RetailRatingDto(
                product.getRating().getRatingValue(),
                product.getRating().getReviewCount(),
                product.getRating().getRatingDistribution(),
                product.getRating().getLastReviewed()
            );
        }
        return new ProductResponseDto(
            product.getId(),
            product.getTitle(),
            product.getPrice(),
            product.getDescription(),
            product.getCategory(),
            product.getImage(),
            product.getUuid(),
            product.getBrand(),
            product.getMaterial(),
            product.getColor(),
            product.getWeightKg(),
            product.getStockQuantity(),
            ratingDto
        );
    }

    public RetailProduct patchEntity(ProductPatchRequestDto patchDto, RetailProduct existing) {
        if (patchDto.title() != null) {
            existing.setTitle(patchDto.title().trim());
        }
        if (patchDto.brand() != null) {
            existing.setBrand(patchDto.brand().trim());
        }
        if (patchDto.material() != null) {
            existing.setMaterial(patchDto.material().trim());
        }
        if (patchDto.color() != null) {
            existing.setColor(patchDto.color().trim());
        }
        if (patchDto.weightKg() != null) {
            existing.setWeightKg(patchDto.weightKg());
        }
        if (patchDto.price() != null) {
            existing.setPrice(patchDto.price());
        }
        if (patchDto.description() != null) {
            existing.setDescription(patchDto.description().trim());
        }
        if (patchDto.category() != null) {
            existing.setCategory(patchDto.category().trim());
        }
        if (patchDto.image() != null) {
            existing.setImage(patchDto.image().trim());
        }
        if (patchDto.stockQuantity() != null) {
            existing.setStockQuantity(patchDto.stockQuantity());
        }
        if (patchDto.rating() != null) {
            RetailRating newRating = existing.getRating();
            if (newRating == null) {
                newRating = new RetailRating();
            }
            if (patchDto.rating().ratingValue() != null) {
                newRating.setRatingValue(patchDto.rating().ratingValue());
            }
            if (patchDto.rating().reviewCount() != null) {
                newRating.setReviewCount(patchDto.rating().reviewCount());
            }
            if (patchDto.rating().ratingDistribution() != null) {
                newRating.setRatingDistribution(patchDto.rating().ratingDistribution());
            }
            if (patchDto.rating().lastReviewed() != null) {
                newRating.setLastReviewed(patchDto.rating().lastReviewed());
            }
            existing.setRating(newRating);
        }
        return existing;
    }
}
