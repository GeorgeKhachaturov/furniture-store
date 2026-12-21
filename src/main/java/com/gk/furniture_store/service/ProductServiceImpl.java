package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.ProductRequest;
import com.gk.furniture_store.dto.ProductResponse;
import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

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
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.search(keyword, pageable);
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));
        ProductResponse response = new ProductResponse(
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

        return response;
    }

    @Override
    public Page<ProductResponse> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductResponse> getProductsByColor(String color, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ProductResponse> getProductsBySubCategoryName(String subCategoryName, Pageable pageable) {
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
    public ProductResponse createProduct(ProductRequest request) {
        return null;
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        return null;
    }

    @Override
    public ProductResponse updateProductStatus(Long id, Status status) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }

    @Override
    public void updateStock(Long productId, Integer quantity) {

    }

    @Override
    public void makeDiscount(Long productId, Integer percentageInt) {

    }

    @Override
    public void updateDiscount(Long productId, Integer percentageInt) {

    }

    @Override
    public void removeDiscount(Long productId) {

    }
}
