package com.gk.furniture_store.dto;

import com.gk.furniture_store.entity.CartItem;

import java.math.BigDecimal;
import java.util.List;

public record CartResponse(Long id, List<CartItem> itemList, BigDecimal total) {
    public record CartItem(Long productId, String name, BigDecimal price,
                       Integer quantity, BigDecimal lineTotal) {
    }
}
