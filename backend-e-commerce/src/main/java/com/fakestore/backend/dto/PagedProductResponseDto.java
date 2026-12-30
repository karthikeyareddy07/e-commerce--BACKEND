package com.retail.backend.dto;

import java.util.List;

/**
 * Clean pagination wrapper returned by paginated endpoints.
 */
public record PagedProductResponseDto(
    List<ProductResponseDto> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {
}
