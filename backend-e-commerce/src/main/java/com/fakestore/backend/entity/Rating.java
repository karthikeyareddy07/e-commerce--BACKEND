package com.retail.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.time.Instant;

/**
 * Embeddable value object representing a product's enriched rating with distribution.
 * Stored as rating_value, review_count, rating_distribution, and last_reviewed columns
 * inside the retail_products table to avoid an unnecessary join.
 */
@Embeddable
public class RetailRating {

    @Column(name = "rating_value", precision = 3, scale = 1, nullable = false)
    private BigDecimal ratingValue;

    @Column(name = "review_count", nullable = false)
    private Integer reviewCount;

    @Column(name = "rating_distribution", columnDefinition = "JSON")
    private String ratingDistribution;

    @Column(name = "last_reviewed")
    private Instant lastReviewed;

    public RetailRating() {
    }

    public RetailRating(BigDecimal ratingValue, Integer reviewCount,
                        String ratingDistribution, Instant lastReviewed) {
        this.ratingValue = ratingValue;
        this.reviewCount = reviewCount;
        this.ratingDistribution = ratingDistribution;
        this.lastReviewed = lastReviewed;
    }

    public BigDecimal getRatingValue() {
        return ratingValue;
    }

    public void setRatingValue(BigDecimal ratingValue) {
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

    public Instant getLastReviewed() {
        return lastReviewed;
    }

    public void setLastReviewed(Instant lastReviewed) {
        this.lastReviewed = lastReviewed;
    }
}
