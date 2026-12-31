package com.retail.backend.config;

import jakarta.validation.constraints.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Objects;

/**
 * Builds a validated Pageable instance from request parameters.
 * Ensures page >= 0 and size is between 1 and 100.
 */
public class BuildablePageable {

    private BuildablePageable() {
        // utility class
    }

    /**
     * Creates a PageRequest from page, size, and sort parameters with validation.
     *
     * @param page  the page number (0-indexed, must be >= 0)
     * @param size  the page size (must be between 1 and 100)
     * @param sortBy the field to sort by
     * @param sortDir the sort direction ("asc" or "desc")
     * @return a valid PageRequest instance
     * @throws IllegalArgumentException if page < 0 or size is out of range
     */
    public static PageRequest of(int page, int size, String sortBy, String sortDir) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        Sort sort = Sort.by(sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        return PageRequest.of(page, size, sort);
    }

    /**
     * Validates that a page number is non-negative.
     */
    public static void validatePage(int page) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number must not be negative");
        }
    }

    /**
     * Validates that a page size is between 1 and 100.
     */
    public static void validateSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BuildablePageable that = (BuildablePageable) o;
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash();
    }

    @Override
    public String toString() {
        return "BuildablePageable{}";
    }
}