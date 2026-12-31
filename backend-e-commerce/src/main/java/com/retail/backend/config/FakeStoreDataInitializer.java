package com.retail.backend.config;

import com.retail.backend.model.RetailProduct;
import com.retail.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Initializes sample retail product data on application startup.
 * Only runs if the database is empty to avoid duplicating data.
 */
@Component
public class FakeStoreDataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if the database is empty
        if (productRepository.count() == 0) {
            // Sample product data - in production, this would fetch from FakeStore API
            RetailProduct headphones = new RetailProduct();
            headphones.setTitle("Wireless Headphones");
            headphones.setDescription("High-quality wireless headphones with noise cancellation");
            headphones.setPrice(BigDecimal.valueOf(99.99));
            headphones.setStockQuantity(50);
            headphones.setCategory("Electronics");
            headphones.setBrand("AudioTech");
            headphones.setMaterial("Plastic");
            headphones.setColor("Black");
            headphones.setImageUrl("https://example.com/headphones.jpg");
            headphones.setWeightKg(0.3);

            RetailProduct smartWatch = new RetailProduct();
            smartWatch.setTitle("Smart Watch");
            smartWatch.setDescription("Feature-rich smart watch with health tracking");
            smartWatch.setPrice(BigDecimal.valueOf(199.99));
            smartWatch.setStockQuantity(30);
            smartWatch.setCategory("Electronics");
            smartWatch.setBrand("WearTech");
            smartWatch.setMaterial("Metal");
            smartWatch.setColor("Silver");
            smartWatch.setImageUrl("https://example.com/smartwatch.jpg");
            smartWatch.setWeightKg(0.1);

            RetailProduct runningShoes = new RetailProduct();
            runningShoes.setTitle("Running Shoes");
            runningShoes.setDescription("Comfortable running shoes for athletes");
            runningShoes.setPrice(BigDecimal.valueOf(79.99));
            runningShoes.setStockQuantity(100);
            runningShoes.setCategory("Footwear");
            runningShoes.setBrand("RunFast");
            runningShoes.setMaterial("Mesh");
            runningShoes.setColor("Blue");
            runningShoes.setImageUrl("https://example.com/runningshoes.jpg");
            runningShoes.setWeightKg(0.8);

            RetailProduct coffeeMaker = new RetailProduct();
            coffeeMaker.setTitle("Coffee Maker");
            coffeeMaker.setDescription("Programmable coffee maker with timer");
            coffeeMaker.setPrice(BigDecimal.valueOf(49.99));
            coffeeMaker.setStockQuantity(20);
            coffeeMaker.setCategory("Appliances");
            coffeeMaker.setBrand("BrewMaster");
            coffeeMaker.setMaterial("Stainless Steel");
            coffeeMaker.setColor("Black");
            coffeeMaker.setImageUrl("https://example.com/coffeemaker.jpg");
            coffeeMaker.setWeightKg(2.5);

            RetailProduct laptopStand = new RetailProduct();
            laptopStand.setTitle("Laptop Stand");
            laptopStand.setDescription("Ergonomic laptop stand with adjustable height");
            laptopStand.setPrice(BigDecimal.valueOf(34.99));
            laptopStand.setStockQuantity(75);
            laptopStand.setCategory("Accessories");
            laptopStand.setBrand("ErgoTech");
            laptopStand.setMaterial("Aluminum");
            laptopStand.setColor("Gray");
            laptopStand.setImageUrl("https://example.com/laptopstand.jpg");
            laptopStand.setWeightKg(1.2);

            List<RetailProduct> sampleProducts = List.of(
                headphones, smartWatch, runningShoes, coffeeMaker, laptopStand
            );

            for (RetailProduct product : sampleProducts) {
                productRepository.save(product);
            }
        }
    }
}