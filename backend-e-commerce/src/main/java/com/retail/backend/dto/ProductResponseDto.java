package com.retail.backend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO for representing a retail product in API responses.
 * Enriched with computed fields beyond the basic Fake Store schema.
 */
public class ProductResponseDto {

    private Long id;

    private String uuid;

    @Size(max = 500, message = "Title must be at most 500 characters")
    private String title;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be at least 0.01")
    @DecimalMax(value = "999999.99", message = "Price must not exceed 999999.99")
    private BigDecimal price;

    @Size(max = 2000, message = "Description must be at most 2000 characters")
    private String description;

    @Size(max = 100, message = "Category must be at most 100 characters")
    private String category;

    @Size(max = 200, message = "Brand must be at most 200 characters")
    private String brand;

    @Size(max = 200, message = "Material must be at most 200 characters")
    private String material;

    @Size(max = 50, message = "Color must be at most 50 characters")
    private String color;

    @Size(max = 2048, message = "Image URL must be at most 2048 characters")
    private String imageUrl;

    @Min(value = 0, message = "Stock quantity must be at least 0")
    private Integer stockQuantity;

    @Embedded
    private RetailRatingDto ratingDto;

    public ProductResponseDto() {
    }

    public ProductResponseDto(Long id, String uuid, String title, BigDecimal price, String description,
                             String category, String brand, String material, String color,
                             String imageUrl, Integer stockQuantity, RetailRatingDto ratingDto) {
        this.id = id;
        this.uuid = uuid;
        this.title = title;
        this.price = price;
        this.description = description;
        this.category = category;
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.imageUrl = imageUrl;
        this.stockQuantity = stockQuantity;
        this.ratingDto = ratingDto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public RetailRatingDto getRatingDto() {
        return ratingDto;
    }

    public void setRatingDto(RetailRatingDto ratingDto) {
        this.ratingDto = ratingDto;
    }
}
