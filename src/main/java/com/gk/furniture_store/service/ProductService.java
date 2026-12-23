package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.ProductRequest;
import com.gk.furniture_store.dto.ProductResponse;
import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface ProductService {

    //// --- Customer methods --- ////

    Page<Product> getAllProducts(Pageable pageable);

    // search filter
    Page<Product> searchProducts(String keyword,
                                 String subCategoryName,
                                 String color,
                                 BigDecimal minPrice,
                                 BigDecimal maxPrice,
                                 Pageable pageable);

    ProductResponse getProductById(Long productId);

    //// --- Admin methods --- ////

    ProductResponse getProductBySku(String sku);

    // get products whose quantity are less that number provided
    Page<Product> getLowStockProducts(Integer quantity, Status status, Pageable pageable);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse updateProductStatus(Long id, Status status);

    void deleteProduct(Long id);

    void updateStock(Long productId, Integer quantity);

    ProductResponse makeDiscount(Long productId, Integer percentageInt);

    ProductResponse updateDiscount(Long productId, Integer percentageInt);

    ProductResponse removeDiscount(Long productId);

}
