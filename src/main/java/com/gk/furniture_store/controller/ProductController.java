package com.gk.furniture_store.controller;

import com.gk.furniture_store.dto.ProductRequest;
import com.gk.furniture_store.dto.ProductResponse;
import com.gk.furniture_store.entity.Product;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.repository.ProductRepository;
import com.gk.furniture_store.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Set<String> SORTABLE = Set.of("name", "sellingPrice", "color");

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<Product> getProducts(
            @RequestParam(value = "pageNo", defaultValue = "0") int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "5") int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(value = "direction", defaultValue = "ASC") String direction,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String subCategoryName,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {

        if (!SORTABLE.contains(sortBy)) {
            sortBy = "id";
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        return productService.searchProducts(keyword, subCategoryName, color, minPrice, maxPrice, pageable);
    }

    @GetMapping("/{productId}")
    public ProductResponse getProductById(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    // Admin Functionality

    @GetMapping("/sku/{sku}")
    public ProductResponse getProductBySku(@PathVariable String sku) {
        return productService.getProductBySku(sku);
    }

    @GetMapping("/inventory/low-stock")
    public Page<Product> getLowStockProducts(
            @RequestParam(value = "pageNo", defaultValue = "0") int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "3") int pageSize,
            @RequestParam(value = "status", defaultValue = "ACTIVE") Status status,
            @RequestParam(value = "quantity", defaultValue = "5") Integer quantity
    ) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return productService.getLowStockProducts(quantity, status, pageable);
    }

    @PostMapping
    public ProductResponse createNewProduct(@Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    @PutMapping("/{productId}")
    public ProductResponse updateProduct(@Valid @RequestBody ProductRequest request, @PathVariable Long productId) {
        return productService.updateProduct(productId, request);
    }

    @PatchMapping("/status/{productId}")
    public ProductResponse updateProductStatus(@PathVariable Long productId, @RequestParam("status") Status status) {
        return productService.updateProductStatus(productId, status);
    }

    @DeleteMapping("/{productId}")
    public void deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
    }

    @PatchMapping("/inventory/stock/{productId}")
    public void updateStock(@PathVariable Long productId, @RequestParam("quantity") Integer quantity) {
        productService.updateStock(productId, quantity);
    }

    // discount endpoints

    @PostMapping("/{productId}/discount")
    public ProductResponse makeDiscount(@PathVariable Long productId, @RequestParam("percentage") Integer percentage) {
        return productService.makeDiscount(productId, percentage);
    }

    @DeleteMapping("/{productId}/discount")
    public ProductResponse removeDiscount(@PathVariable Long productId) {
        return productService.removeDiscount(productId);
    }

    @PutMapping("/{productId}/discount")
    public ProductResponse updateDiscount(
            @PathVariable Long productId,
            @RequestParam Integer percentage) {
        return productService.updateDiscount(productId, percentage);
    }
}
