package com.retail.backend.repository;

import com.retail.backend.model.RetailProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<RetailProduct, Long> {

    List<RetailProduct> findByTitleContainingIgnoreCase(String title);

    List<RetailProduct> findByTitleIgnoreCase(String title);

    List<RetailProduct> findByPriceLessThan(BigDecimal price);

    List<RetailProduct> findByPrice(BigDecimal price);

    List<RetailProduct> findByStockQuantityGreaterThan(Integer stockQuantity);

    Page<RetailProduct> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    @Query("SELECT p FROM RetailProduct p WHERE LOWER(p.title) LIKE LOWER(CONCAT('%', :title, '%')) AND p.price = :price")
    List<RetailProduct> findByTitleContainingIgnoreCaseAndPrice(String title, BigDecimal price);

    List<RetailProduct> findByCategoryIgnoreCase(String category);

    Page<RetailProduct> findByCategoryIgnoreCase(String category, Pageable pageable);

    List<RetailProduct> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    @Query("SELECT DISTINCT p.category FROM RetailProduct p")
    List<String> findDistinctCategories();

    List<RetailProduct> findByCategoryContainingIgnoreCase(String category);

    List<RetailProduct> findByBrandIgnoreCase(String brand);

    List<RetailProduct> findByStockQuantityLessThanEqual(Integer threshold);

    Optional<RetailProduct> findByUuid(String uuid);
}
