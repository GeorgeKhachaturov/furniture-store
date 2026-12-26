package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;

public record SubCategoryResponse(
        Long id,
        String name,
        Category category,
        Status status
) {
}
