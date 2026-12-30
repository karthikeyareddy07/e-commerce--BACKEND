package com.retail.backend.repository;

import com.retail.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByTitleContaining(String title);

    List<Product> findByPriceLessThan(BigDecimal price);

    List<Product> findByQuantityGreaterThan(Integer quantity);
}