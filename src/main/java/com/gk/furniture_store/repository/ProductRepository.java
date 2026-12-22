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
    select s from Product s
        where s.subCategoryId.name = :subCategoryName
    """)
    Page<Product> findBySubCategoryName(
            @Param("subCategoryName") String subCategoryName, Pageable pageable);

    Page<Product> findByColor(String color, Pageable pageable);

    @Query("""
    select s from Product s
        where (:keyword is null
            or LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            or LOWER(s.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
            or LOWER(s.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
          and (:subCategoryName is null or LOWER(s.subCategoryId.name) = LOWER(:subCategoryName))
          and (:color is null or LOWER(s.color) = LOWER(:color))
          and (:minPrice is null or s.sellingPrice >= :minPrice)
          and (:maxPrice is null or s.sellingPrice <= :maxPrice)
          and (s.status = com.gk.furniture_store.entity.Status.ACTIVE)
    """)
    Page<Product> search(
            @Param("keyword") String keyword,
            @Param("subCategoryName") String subCategoryName,
            @Param("color") String color,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            Pageable pageable
    );

    // admin functionality

    Optional<Product> findBySku(String sku);

    Page<Product> findByQuantityLessThanEqualAndStatus(Integer quantity, Status status, Pageable pageable);
}
