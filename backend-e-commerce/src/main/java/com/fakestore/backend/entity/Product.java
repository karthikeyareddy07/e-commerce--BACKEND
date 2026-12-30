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
import java.util.UUID;

/**
 * JPA entity mapped to the {@code retail_products} table in MySQL.
 * Uses UUID primary key generation. New fields: uuid, brand, material, color,
 * weightKg, stockQuantity. Rating is now an embedded RetailRating with enriched structure.
 */
@Entity
@Table(
    name = "retail_products",
    indexes = {
        @Index(name = "idx_retail_products_title", columnList = "title"),
        @Index(name = "idx_retail_products_category", columnList = "category"),
        @Index(name = "idx_retail_products_price", columnList = "price"),
        @Index(name = "idx_retail_products_uuid", columnList = "uuid"),
        @Index(name = "idx_retail_products_brand", columnList = "brand"),
        @Index(name = "idx_retail_products_color", columnList = "color")
    }
)
public class RetailProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length = 36, unique = true, columnDefinition = "VARCHAR(36)")
    private String uuid;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 100)
    private String brand;

    @Column(length = 50)
    private String material;

    @Column(length = 20)
    private String color;

    @Column(precision = 5, scale = 2)
    private BigDecimal price;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String category;

    @Column(name = "image_url", length = 1024)
    private String image;

    @Embedded
    private RetailRating rating;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 100")
    private Integer stockQuantity;

    public RetailProduct() {
        this.uuid = UUID.randomUUID().toString();
    }

    public RetailProduct(String title, BigDecimal price, String description,
                         String category, String image, RetailRating rating,
                         Integer stockQuantity) {
        this();
        this.title = title;
        this.price = price;
        this.description = description;
        this.category = category;
        this.image = image;
        this.rating = rating;
        this.stockQuantity = stockQuantity;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public RetailRating getRating() {
        return rating;
    }

    public void setRating(RetailRating rating) {
        this.rating = rating;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
