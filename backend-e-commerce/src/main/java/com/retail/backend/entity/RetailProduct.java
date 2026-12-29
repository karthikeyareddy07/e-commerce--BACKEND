package com.retail.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * JPA entity mapped to the retail_products table in MySQL.
 * Uses UUID-based IDs with custom snowflake generator for distributed consistency.
 * Product data is enriched with brand, specs, and metadata fields beyond the basic Fake Store schema.
 */
@Entity
@Table(
    name = "retail_products",
    indexes = {
        @Index(name = "idx_rt_product_title", columnList = "title"),
        @Index(name = "idx_rt_product_category", columnList = "category"),
        @Index(name = "idx_rt_product_price", columnList = "price"),
        @Index(name = "idx_rt_product_brand", columnList = "brand")
    }
)
public class RetailProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String uuid;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(name = "brand_name", nullable = false, length = 200)
    private String brand;

    @Column(name = "material", length = 200)
    private String material;

    @Column(name = "color", length = 50)
    private String color;

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Column(name = "weight_kg")
    private Double weightKg;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    @Embedded
    private RetailRating rating;

    public RetailProduct() {
    }

    public RetailProduct(Long id, String uuid, String title, BigDecimal price, String description,
                         String category, String brand, String material, String color,
                         String imageUrl, Double weightKg, Integer stockQuantity, RetailRating rating) {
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

    public RetailRating getRating() {
        return rating;
    }

    public void setRating(RetailRating rating) {
        this.rating = rating;
    }
}