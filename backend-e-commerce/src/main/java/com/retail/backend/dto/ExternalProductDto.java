package com.retail.backend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ExternalProductDto {

    private Long id;

    @NotBlank(message = "Product title is required")
    private String title;

    @Size(max = 500, message = "Brand cannot exceed 500 characters")
    private String brand;

    @NotNull(message = "Price is required")
    private BigDecimal price;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @Size(max = 255, message = "Image URL cannot exceed 255 characters")
    private String image;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}