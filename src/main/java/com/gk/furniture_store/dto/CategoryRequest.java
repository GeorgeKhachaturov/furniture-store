package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Status;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @NotBlank(message="Name cannot be empty")
        @Size(min=5, max=100, message = "Name must be between 2 and 100 characters")
        String name,
        Status status
) {
}
