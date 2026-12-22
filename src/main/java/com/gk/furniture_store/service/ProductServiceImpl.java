package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.ProductRequest;
import com.gk.furniture_store.dto.ProductResponse;
import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Page<Product> searchProducts(
            String keyword,
            String subCategoryName,
            String color,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable) {
        return productRepository.search(keyword, subCategoryName, color, minPrice, maxPrice, pageable);
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));
        ProductResponse productResponse = new ProductResponse(
                tempProduct.getId(),
                tempProduct.getName(),
                tempProduct.getSku(),
                tempProduct.getDescription(),
                tempProduct.getBrand(),
                tempProduct.getPurchaseCost(),
                tempProduct.getSellingPrice(),
                tempProduct.getDiscount(),
                tempProduct.getWeightKg(),
                tempProduct.getLengthCm(),
                tempProduct.getWidthCm(),
                tempProduct.getHeightCm(),
                tempProduct.getSub_category_id(),
                tempProduct.getColor(),
                tempProduct.getStatus()
        );

        return productResponse;
    }

    @Override
    public Page<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return productRepository.findBySellingPriceBetween(minPrice, maxPrice, pageable);
    }

    @Override
    public Page<Product> getProductsByColor(String color, Pageable pageable) {
        return productRepository.findByColor(color, pageable);
    }

    @Override
    public Page<Product> getProductsBySubCategoryName(String subCategoryName, Pageable pageable) {
        return null;
    }

    @Override
    public ProductResponse getProductBySku(String sku) {
        return null;
    }

    @Override
    public Page<ProductResponse> getLowStockProducts(Integer quantity, Pageable pageable) {
        return null;
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        return null;
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        return null;
    }

    @Override
    @Transactional
    public ProductResponse updateProductStatus(Long id, Status status) {
        return null;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {

    }

    @Override
    @Transactional
    public void updateStock(Long productId, Integer quantity) {

    }

    @Override
    @Transactional
    public void makeDiscount(Long productId, Integer percentageInt) {

    }

    @Override
    @Transactional
    public void updateDiscount(Long productId, Integer percentageInt) {

    }

    @Override
    @Transactional
    public void removeDiscount(Long productId) {

    }
}
