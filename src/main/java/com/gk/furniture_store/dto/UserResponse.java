package com.gk.furniture_store.dto;

public record UserResponse(
        Long id,
        String name,
        String lastName,
        String email
) {
}
