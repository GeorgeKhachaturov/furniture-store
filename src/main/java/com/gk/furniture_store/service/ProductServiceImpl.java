package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.ProductRequest;
import com.gk.furniture_store.dto.ProductResponse;
import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.ProductRepository;
import com.gk.furniture_store.repository.SubCategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.sound.midi.Soundbank;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final SubCategoryRepository subCategoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, SubCategoryRepository subCategoryRepository) {
        this.productRepository = productRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    // Customer Functionality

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
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    // Admin Functionality

    @Override
    public ProductResponse getProductBySku(String sku) {
        Product tempProduct = productRepository.findBySku(sku)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with sku: " + sku));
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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    public Page<Product> getLowStockProducts(Integer quantity, Status status, Pageable pageable) {
        return productRepository.findByQuantityLessThanEqualAndStatus(quantity, status, pageable);
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        SubCategory subCategory = subCategoryRepository.findById(request.subCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "SubCategory not found with id: " + request.subCategoryId()));

        Product newProduct = new Product(
                request.name(), request.sku(), request.description(), request.brand(), request.purchaseCost(),
                request.sellingPrice(), request.discount(), request.weightKg(), request.lengthCm(), request.widthCm(),
                request.heightCm(), subCategory, request.color(), request.status(), request.quantity()
        );

        productRepository.save(newProduct);
        ProductResponse productResponse = new ProductResponse(
                newProduct.getId(),
                newProduct.getName(),
                newProduct.getSku(),
                newProduct.getDescription(),
                newProduct.getBrand(),
                newProduct.getPurchaseCost(),
                newProduct.getSellingPrice(),
                newProduct.getDiscount(),
                newProduct.getWeightKg(),
                newProduct.getLengthCm(),
                newProduct.getWidthCm(),
                newProduct.getHeightCm(),
                newProduct.getSub_category_id(),
                newProduct.getColor(),
                newProduct.getStatus(),
                newProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product tempProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        tempProduct.setName(request.name());
        tempProduct.setSku(request.sku());
        tempProduct.setDescription(request.description());
        tempProduct.setBrand(request.brand());
        tempProduct.setPurchaseCost(request.purchaseCost());
        tempProduct.setSellingPrice(request.sellingPrice());
        tempProduct.setDiscount(request.discount());
        tempProduct.setWeightKg(request.weightKg());
        tempProduct.setLengthCm(request.lengthCm());
        tempProduct.setWidthCm(request.widthCm());
        tempProduct.setHeightCm(request.heightCm());

        SubCategory tempSubCategory = subCategoryRepository.findById(request.subCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "SubCategory not found with id: " + request.subCategoryId()));

        tempProduct.setSub_category_id(tempSubCategory);
        tempProduct.setColor(request.color());
        tempProduct.setStatus(request.status());
        tempProduct.setQuantity(request.quantity());

        productRepository.save(tempProduct);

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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    @Transactional
    public ProductResponse updateProductStatus(Long id, Status status) {
        Product tempProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        tempProduct.setStatus(status);
        productRepository.save(tempProduct);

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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void updateStock(Long productId, Integer quantity) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        tempProduct.setQuantity(quantity);
        productRepository.save(tempProduct);
    }

    @Override
    @Transactional
    public ProductResponse makeDiscount(Long productId, Integer percentageInt) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        tempProduct.setDiscount(percentageInt);

        BigDecimal discount = tempProduct.getSellingPrice().multiply(BigDecimal.valueOf(percentageInt)).movePointLeft(2);
        BigDecimal priceAfterDiscount = tempProduct.getSellingPrice().subtract(discount);

        tempProduct.setSellingPrice(priceAfterDiscount);
        productRepository.save(tempProduct);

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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    @Transactional
    public ProductResponse updateDiscount(Long productId, Integer percentageInt) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + productId));

        BigDecimal originalPrice = tempProduct.getSellingPrice()
                .divide(
                        BigDecimal.ONE.subtract(
                                BigDecimal.valueOf(tempProduct.getDiscount()).movePointLeft(2)
                        ),
                        2,
                        RoundingMode.HALF_UP
                );

        BigDecimal newDiscountedPrice = originalPrice.multiply(
                BigDecimal.ONE.subtract(
                        BigDecimal.valueOf(percentageInt).movePointLeft(2)
                )
        );

        tempProduct.setSellingPrice(newDiscountedPrice);
        tempProduct.setDiscount(percentageInt);

        productRepository.save(tempProduct);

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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }

    @Override
    @Transactional
    public ProductResponse removeDiscount(Long productId) {
        Product tempProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        BigDecimal originalPrice = tempProduct.getSellingPrice()
                .divide(
                        BigDecimal.ONE.subtract(
                                BigDecimal.valueOf(tempProduct.getDiscount())
                                        .movePointLeft(2)
                        ),
                        2,
                        RoundingMode.HALF_UP
                );
        tempProduct.setSellingPrice(originalPrice);
        tempProduct.setDiscount(0);
        productRepository.save(tempProduct);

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
                tempProduct.getStatus(),
                tempProduct.getQuantity()
        );

        return productResponse;
    }
}
