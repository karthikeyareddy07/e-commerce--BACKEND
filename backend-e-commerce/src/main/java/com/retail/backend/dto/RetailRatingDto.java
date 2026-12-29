package com.retail.backend.dto;

import java.time.LocalDate;

/**
 * DTO for retail product rating information.
 * Contains rating value, review count, and distribution data.
 */
public class RetailRatingDto {

    private Double ratingValue;

    private Integer reviewCount;

    private String ratingDistribution;

    private LocalDate lastReviewed;

    public RetailRatingDto() {
    }

    public RetailRatingDto(Double ratingValue, Integer reviewCount, String ratingDistribution, LocalDate lastReviewed) {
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

    public LocalDate getLastReviewed() {
        return lastReviewed;
    }

    public void setLastReviewed(LocalDate lastReviewed) {
        this.lastReviewed = lastReviewed;
    }
}
