package com.retail.backend.controller;

import com.retail.backend.dto.ProductRequestDto;
import com.retail.backend.dto.ProductResponseDto;
import com.retail.backend.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductService productService;

    @BeforeEach
    void setUp() {
        // Initialize test data
    }

    @Test
    void whenGetAllProducts_thenReturnProductList() {
        ProductRequestDto productDto = new ProductRequestDto();
        productDto.setTitle("Test Product");
        productDto.setPrice(BigDecimal.valueOf(99.99));

        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setTitle("Test Product");
        responseDto.setPrice(BigDecimal.valueOf(99.99));

        when(productService.getAllProducts()).thenReturn(Arrays.asList(responseDto));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void whenCreateProduct_thenReturnCreated() {
        ProductRequestDto productDto = new ProductRequestDto();
        productDto.setTitle("New Product");
        productDto.setPrice(BigDecimal.valueOf(49.99));

        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setTitle("New Product");
        responseDto.setPrice(BigDecimal.valueOf(49.99));

        when(productService.createProduct(productDto)).thenReturn(responseDto);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"New Product\",\"price\":49.99}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("New Product"));
    }
}