package com.retail.backend.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO for product response and request payloads.
 * Contains enriched fields (uuid, brand, material, color, weightKg, stockQuantity).
 */
public class Product {

    private Long id;

    private String uuid;

    @NotBlank(message = "Title is required")
    @Size(max = 500, message = "Title must not exceed 500 characters")
    private String title;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @NotBlank(message = "Brand is required")
    @Size(max = 200, message = "Brand must not exceed 200 characters")
    private String brand;

    @Size(max = 200, message = "Material must not exceed 200 characters")
    private String material;

    @Size(max = 50, message = "Color must not exceed 50 characters")
    private String color;

    @NotBlank(message = "Image URL is required")
    @Size(max = 2048, message = "Image URL must not exceed 2048 characters")
    private String imageUrl;

    @PositiveOrZero(message = "Weight must be non-negative")
    private Double weightKg;

    @PositiveOrZero(message = "Stock quantity must be non-negative")
    private Integer stockQuantity;

    private Rating rating;

    public Product() {
    }

    public Product(Long id, String uuid, String title, BigDecimal price, String description,
                   String category, String brand, String material, String color,
                   String imageUrl, Double weightKg, Integer stockQuantity, Rating rating) {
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
        this.weightKg = weightKg;
        this.stockQuantity = stockQuantity;
        this.rating = rating;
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

    public Double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(Double weightKg) {
        this.weightKg = weightKg;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Rating getRating() {
        return rating;
    }

    public void setRating(Rating rating) {
        this.rating = rating;
    }
}