package com.retail.backend.repository;

import com.retail.backend.model.RetailProduct;
import com.retail.backend.model.RetailRating;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void categoryPagesMatchExactlyIgnoringCase() {
        var first = org.springframework.data.domain.PageRequest.of(0, 1);
        var result = productRepository.findByCategoryIgnoreCase("JEWELERY", first);
        assertEquals(1, result.getTotalElements());
        assertEquals("jewelery", result.getContent().get(0).getCategory());
        assertTrue(productRepository.findByCategoryIgnoreCase("jewelery", first.next()).isEmpty());
        assertTrue(productRepository.findByCategoryIgnoreCase("jewel", first).isEmpty());
    }

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        productRepository.save(new RetailProduct(
            null,
            "test-uuid-1",
            "Mens Cotton Jacket",
            new BigDecimal("55.99"),
            "Great outerwear jacket",
            "men's clothing",
            "TestBrand",
            "Cotton",
            "Blue",
            "https://example.com/jacket.jpg",
            1.5,
            50,
            new RetailRating(4.7, 500)
        ));
        productRepository.save(new RetailProduct(
            null,
            "test-uuid-2",
            "Solid Gold Petite Micropave",
            new BigDecimal("168.00"),
            "Satisfaction guaranteed",
            "jewelery",
            "GoldBrand",
            "Gold",
            "Yellow",
            "https://example.com/ring.jpg",
            0.1,
            10,
            new RetailRating(3.9, 70)
        ));
    }

    @Test
    void derivedQueriesReturnExpectedResults() {
        assertEquals(1, productRepository.findByTitleContainingIgnoreCase("cotton").size());
        assertEquals(1, productRepository.findByTitleIgnoreCase("mens cotton jacket").size());
        assertEquals(1, productRepository.findByPrice(new BigDecimal("55.99")).size());
        assertEquals(1, productRepository.findByTitleContainingIgnoreCaseAndPrice("mens cotton jacket", new BigDecimal("55.99")).size());
        assertEquals(1, productRepository.findByCategoryIgnoreCase("JEWELERY").size());

        List<RetailProduct> inRange = productRepository.findByPriceBetween(new BigDecimal("50.00"), new BigDecimal("200.00"));
        assertEquals(2, inRange.size());
        assertEquals(new BigDecimal("55.99"), inRange.get(0).getPrice());
    }

    @Test
    void findByBrandIgnoreCaseReturnsExpected() {
        List<RetailProduct> products = productRepository.findByBrandIgnoreCase("testbrand");
        assertEquals(1, products.size());
        assertEquals("Mens Cotton Jacket", products.get(0).getTitle());
    }

    @Test
    void findByStockQuantityLessThanEqualReturnsExpected() {
        List<RetailProduct> products = productRepository.findByStockQuantityLessThanEqual(20);
        assertEquals(1, products.size());
        assertEquals("Solid Gold Petite Micropave", products.get(0).getTitle());
    }

    @Test
    void findByUuidReturnsExpected() {
        var product = productRepository.findByUuid("test-uuid-1");
        assertTrue(product.isPresent());
        assertEquals("Mens Cotton Jacket", product.get().getTitle());
    }

    @Test
    void findDistinctCategoriesReturnsExpected() {
        List<String> categories = productRepository.findDistinctCategories();
        assertEquals(2, categories.size());
    }
}
