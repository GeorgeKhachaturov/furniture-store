package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.Status;

public record CategoryResponse(
        Long id,
        String name,
        Status status
) {
}
