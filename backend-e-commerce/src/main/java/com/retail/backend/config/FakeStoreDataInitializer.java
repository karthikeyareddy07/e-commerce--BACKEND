package com.retail.backend.config;

import com.retail.backend.entity.Product;
import com.retail.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class FakeStoreDataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if the database is empty
        if (productRepository.count() == 0) {
            // Sample product data - in production, this would fetch from FakeStore API
            List<Product> sampleProducts = List.of(
                    new Product("Wireless Headphones", "High-quality wireless headphones with noise cancellation", BigDecimal.valueOf(99.99), 50),
                    new Product("Smart Watch", "Feature-rich smart watch with health tracking", BigDecimal.valueOf(199.99), 30),
                    new Product("Running Shoes", "Comfortable running shoes for athletes", BigDecimal.valueOf(79.99), 100),
                    new Product("Coffee Maker", "Programmable coffee maker with timer", BigDecimal.valueOf(49.99), 20),
                    new Product("Laptop Stand", "Ergonomic laptop stand with adjustable height", BigDecimal.valueOf(34.99), 75)
            );

            for (Product product : sampleProducts) {
                product.setCreatedAt(java.time.LocalDateTime.now());
                productRepository.save(product);
            }
        }
    }
}