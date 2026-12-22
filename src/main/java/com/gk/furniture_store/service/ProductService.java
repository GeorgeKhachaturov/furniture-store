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

    // price filter
    Page<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    // color filter
    Page<Product> getProductsByColor(String color, Pageable pageable);

    Page<Product> getProductsBySubCategoryName(String subCategoryName, Pageable pageable);

    //// --- Admin methods --- ////

    ProductResponse getProductBySku(String sku);

    // get products whose quantity are less that number provided
    Page<ProductResponse> getLowStockProducts(Integer quantity, Pageable pageable);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse updateProductStatus(Long id, Status status);

    void deleteProduct(Long id);

    void updateStock(Long productId, Integer quantity);

    void makeDiscount(Long productId, Integer percentageInt);

    void updateDiscount(Long productId, Integer percentageInt);

    void removeDiscount(Long productId);

}
