package com.gk.furniture_store.repository;

import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // customer functionality
    Page<Product> findBySellingPriceBetween(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    @Query("""
    select s.subCategoryId from Product s
        where s.subCategoryId.name = :subCategoryName
        order by s.subCategoryId asc
    """)
    Page<Product> findBySubCategoryName(
            @Param("subCategoryName") String subCategoryName, Pageable pageable);

    Page<Product> findByColor(String color, Pageable pageable);

    @Query("""
    select s from Product s
        where LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            or LOWER(s.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
            or LOWER(s.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Product> search(
            @Param("keyword") String keyword,
            Pageable pageable
    );

    // admin functionality

    Optional<Product> findBySku(String sku);

    Page<Product> findByQuantityLessThanEqualAndStatus(Integer quantity, Status status, Pageable pageable);
}
