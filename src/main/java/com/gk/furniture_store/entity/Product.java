package com.gk.furniture_store.entity;

import com.gk.furniture_store.entity.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    @NotBlank(message="Name cannot be empty")
    @Size(min=2, max=100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Column(name="sku")
    @NotBlank(message="SKU cannot be empty")
    @Size(min=8, max=8, message = "SKU must be 8 uppercase letters or digits")
    private String sku;

    @Column(name="description")
    @NotBlank
    @Size(min=20, max=200, message = "description must be between 20 and 200 characters")
    private String description;

    @Column(name="brand")
    @NotBlank(message="brand name cannot be empty")
    @Size(min=2, max=100, message = "brand name must be between 2 and 100 characters")
    private String brand;

    @Column(name="purchase_cost")
    @NotNull(message="cost cannot be empty.")
    @Min(1)
    private BigDecimal purchaseCost;

    @Column(name="selling_cost")
    @NotNull(message="cost cannot be empty.")
    @Min(1)
    private BigDecimal sellingPrice;

    @Column(name="original_price")
    @Min(1)
    private BigDecimal originalPrice;

    @Column(name="discount")
    private Integer discount = 0;

    @Column(name="weight_kg")
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be at least 1")
    private BigDecimal weightKg;

    @Column(name="length_cm")
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be at least 1")
    private BigDecimal lengthCm;

    @Column(name="width_cm")
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be at least 1")
    private BigDecimal widthCm;

    @Column(name="height_cm")
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be at least 1")
    private BigDecimal heightCm;

    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST, CascadeType.DETACH})
    @JoinColumn(name="sub_category_id", nullable = false)
    private SubCategory subCategoryId;

    @Column(name="color")
    @NotBlank
    @Size(min=2, max=100)
    private String color;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private Status status;

    @Column(name="quantity")
    @Min(1)
    private Integer quantity;

    @CreationTimestamp
    @Column(name="created_at")
    private LocalDateTime createdAt;

    public Product() {
    }

    public Product(String name, String sku, String description, String brand, BigDecimal purchaseCost, BigDecimal sellingPrice, BigDecimal originalPrice, Integer discount, BigDecimal weightKg, BigDecimal lengthCm, BigDecimal widthCm, BigDecimal heightCm, SubCategory subCategoryId, String color, Status status, Integer quantity) {
        this.name = name;
        this.sku = sku;
        this.description = description;
        this.brand = brand;
        this.purchaseCost = purchaseCost;
        this.sellingPrice = sellingPrice;
        this.originalPrice = originalPrice;
        this.discount = discount;
        this.weightKg = weightKg;
        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
        this.subCategoryId = subCategoryId;
        this.color = color;
        this.status = status;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public BigDecimal getPurchaseCost() {
        return purchaseCost;
    }

    public void setPurchaseCost(BigDecimal purchaseCost) {
        this.purchaseCost = purchaseCost;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public BigDecimal getLengthCm() {
        return lengthCm;
    }

    public void setLengthCm(BigDecimal lengthCm) {
        this.lengthCm = lengthCm;
    }

    public BigDecimal getWidthCm() {
        return widthCm;
    }

    public void setWidthCm(BigDecimal widthCm) {
        this.widthCm = widthCm;
    }

    public BigDecimal getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(BigDecimal heightCm) {
        this.heightCm = heightCm;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public SubCategory getSub_category_id() {
        return subCategoryId;
    }

    public void setSub_category_id(SubCategory sub_category_id) {
        this.subCategoryId = sub_category_id;
    }
}
