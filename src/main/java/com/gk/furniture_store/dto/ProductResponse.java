package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        String sku,
        String description,
        String brand,
        BigDecimal purchaseCost,
        BigDecimal sellingPrice,
        Integer discount,
        BigDecimal weightKg,
        BigDecimal lengthCm,
        BigDecimal widthCm,
        BigDecimal heightCm,
        SubCategory subCategoryId,
        String color,
        Status status,
        Integer quantity) {
}
