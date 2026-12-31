package com.retail.backend.controller;

import com.retail.backend.dto.ProductRequestDto;
import com.retail.backend.dto.ProductResponseDto;
import com.retail.backend.dto.RetailRatingDto;
import com.retail.backend.exception.ProductNotFoundException;
import com.retail.backend.handler.GlobalExceptionHandler;
import com.retail.backend.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import(GlobalExceptionHandler.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void categorySearchUsesDefaultPagination() throws Exception {
        when(productService.searchPaginatedByCategory("electronics", 0, 5, "id", "asc"))
            .thenReturn(new com.retail.backend.dto.PagedProductResponseDto(List.of(sampleDto()), 0, 5, 1L, 1));

        mockMvc.perform(get("/products/search/category/page").param("category", "electronics"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].category").value("electronics"))
            .andExpect(jsonPath("$.pageSize").value(5));
    }

    private ProductResponseDto sampleDto() {
        return new ProductResponseDto(
            1L,
            "test-uuid",
            "Sample Product",
            new BigDecimal("29.99"),
            "Sample Description",
            "electronics",
            "TestBrand",
            "Material",
            "Color",
            "https://example.com/img.png",
            100,
            new RetailRatingDto(4.2, 50, null, null)
        );
    }

    @Test
    void getAllProductsReturns200() throws Exception {
        when(productService.getProductsPaged(0, 10, "id", "asc"))
            .thenReturn(new com.retail.backend.dto.PagedProductResponseDto(
                List.of(sampleDto()), 0, 10, 1L, 1));

        mockMvc.perform(get("/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].id").value(1))
            .andExpect(jsonPath("$.content[0].title").value("Sample Product"));
    }

    @Test
    void getProductByIdReturns404WhenNotFound() throws Exception {
        when(productService.getProductById(999L))
            .thenThrow(new ProductNotFoundException("Product not found with id: 999"));

        mockMvc.perform(get("/products/999"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.message").value("Product not found with id: 999"));
    }

    @Test
    void createProductReturns201WhenValid() throws Exception {
        when(productService.createProduct(any(ProductRequestDto.class))).thenReturn(sampleDto());

        String payload = """
            {
              "title": "Sample Product",
              "price": 29.99,
              "description": "Sample Description",
              "category": "electronics",
              "image": "https://example.com/img.png",
              "rating": {
                "ratingValue": 4.2,
                "reviewCount": 50
              },
              "brand": "TestBrand",
              "material": "Material",
              "color": "Color",
              "weightKg": 1.0,
              "stockQuantity": 100,
              "uuid": "123e4567-e89b-12d3-a456-426614174000"
            }
            """;

        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(payload))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void createProductReturns400WhenInvalid() throws Exception {
        String invalidPayload = """
            {
              "title": "",
              "price": -5,
              "description": "",
              "category": "",
              "image": "not-a-url",
              "rating": {
                "ratingValue": 6.5,
                "reviewCount": -1
              },
              "brand": "",
              "material": "",
              "color": "",
              "weightKg": -1,
              "stockQuantity": -1,
              "uuid": "123e4567-e89b-12d3-a456-426614174000"
            }
            """;

        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidPayload))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void deleteProductReturns204() throws Exception {
        doNothing().when(productService).deleteProduct(21L);

        mockMvc.perform(delete("/products/21"))
            .andExpect(status().isNoContent());
    }
}
