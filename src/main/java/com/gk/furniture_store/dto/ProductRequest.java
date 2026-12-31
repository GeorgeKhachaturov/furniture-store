package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message="Name cannot be empty")
        @Size(min=2, max=100, message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message="SKU cannot be empty")
        @Size(min=8, max=8, message = "SKU must be 8 uppercase letters or digits")
        String sku,

        @Size(min=20, max=200, message = "description must be between 20 and 200 characters")
        String description,

        @NotBlank(message="brand name cannot be empty")
        @Size(min=2, max=100, message = "brand name must be between 2 and 100 characters")
        String brand,

        @NotNull(message="cost cannot be empty.")
        @Min(1)
        BigDecimal purchaseCost,

        @NotNull(message="cost cannot be empty.")
        @Min(1)
        BigDecimal sellingPrice,

        @Column(name="original_price")
        @Min(1)
        BigDecimal originalPrice,

        Integer discount,

        @NotNull(message = "Amount is required")
        @Min(value = 1, message = "Amount must be at least 1")
        BigDecimal weightKg,

        @NotNull(message = "Amount is required")
        @Min(value = 1, message = "Amount must be at least 1")
        BigDecimal lengthCm,

        @NotNull(message = "Amount is required")
        @Min(value = 1, message = "Amount must be at least 1")
        BigDecimal widthCm,

        @NotNull(message = "Amount is required")
        @Min(value = 1, message = "Amount must be at least 1")
        BigDecimal heightCm,

        @NotNull(message = "Subcategory is required")
        Long subCategoryId,

        @NotBlank
        @Size(min=2, max=100)
        String color,

        @Enumerated(EnumType.STRING)
        @Column(name="status")
        Status status,

        @Min(1)
        Integer quantity
    ) {
}
