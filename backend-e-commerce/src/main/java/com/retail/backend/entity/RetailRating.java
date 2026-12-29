package com.retail.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Embeddable rating entity for retail products.
 * Contains numerical rating and review count with enhanced metadata.
 */
@Embeddable
public class RetailRating {

    @Column(name = "rating_value", precision = 3, scale = 2)
    private Double ratingValue;

    @Column(name = "review_count")
    private Integer reviewCount;

    @Column(name = "rating_distribution")
    private String ratingDistribution;

    @Column(name = "last_reviewed")
    private java.time.LocalDate lastReviewed;

    public RetailRating() {
    }

    public RetailRating(Double ratingValue, Integer reviewCount, String ratingDistribution, java.time.LocalDate lastReviewed) {
        this.ratingValue = ratingValue;
        this.reviewCount = reviewCount;
        this.ratingDistribution = ratingDistribution;
        this.lastReviewed = lastReviewed;
    }

    public Double getRatingValue() {
        return ratingValue;
    }

    public void setRatingValue(Double ratingValue) {
        this.ratingValue = ratingValue;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public String getRatingDistribution() {
        return ratingDistribution;
    }

    public void setRatingDistribution(String ratingDistribution) {
        this.ratingDistribution = ratingDistribution;
    }

    public java.time.LocalDate getLastReviewed() {
        return lastReviewed;
    }

    public void setLastReviewed(java.time.LocalDate lastReviewed) {
        this.lastReviewed = lastReviewed;
    }
}