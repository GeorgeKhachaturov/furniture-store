package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SubCategoryRequest(
        @NotBlank(message="Name cannot be empty")
        @Size(min=5, max=100, message = "Name must be between 2 and 100 characters")
        String name,
        Category category,
        Status status
) {
}
