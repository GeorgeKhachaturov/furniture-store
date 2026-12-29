package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @Email
        String email,

        @NotBlank
        @Size(min=1, max=70)
        String name,

        @NotBlank
        @Size(min=1, max=70)
        String lastName,

        @NotBlank
        @Size(min=8, max=64, message="password must be between 8 and 64 characters.")
        String password
) {
}
