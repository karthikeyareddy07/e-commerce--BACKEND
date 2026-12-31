package com.retail.backend.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for product rating information.
 */
public class Rating {

    @NotNull(message = "Rate is required")
    @DecimalMin(value = "0.0", message = "Rate must be at least 0.0")
    @Max(value = 5, message = "Rate must not exceed 5.0")
    private Double rate;

    @NotNull(message = "Count is required")
    @Min(value = 0, message = "Count must be non-negative")
    private Integer count;

    public Rating() {
    }

    public Rating(Double rate, Integer count) {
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