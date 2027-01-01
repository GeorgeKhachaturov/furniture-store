package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.CartResponse;
import com.gk.furniture_store.entity.Cart;

public interface CartService {
    CartResponse getCart(String email);
    CartResponse addItem(String email, Long productId, Integer quantity);
    CartResponse updateItemQuantity(String email, Long productId, Integer quantity);
    CartResponse removeItem(String email, Long productId);
    void clearCart(String email);
}
