package com.retail.backend.model;

import jakarta.persistence.Embeddable;

/**
 * Embeddable value object for product rating information.
 */
@Embeddable
public class RetailRating {

    private Double rate;

    private Integer count;

    public RetailRating() {
    }

    public RetailRating(Double rate, Integer count) {
        this.rate = rate;
        this.count = count;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}