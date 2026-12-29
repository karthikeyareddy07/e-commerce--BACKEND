package com.retail.backend.repository;

import com.retail.backend.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySettings;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(testClass = ProductRepositoryTest.class)
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void contextLoads() {
        // Test that the repository context loads successfully
    }
}