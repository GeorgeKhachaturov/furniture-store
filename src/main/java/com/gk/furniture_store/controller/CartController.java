package com.gk.furniture_store.controller;

import com.gk.furniture_store.dto.CartItemRequest;
import com.gk.furniture_store.dto.CartResponse;
import com.gk.furniture_store.dto.UpdateQuantityRequest;
import com.gk.furniture_store.service.CartService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public CartResponse getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }

    @PostMapping("/items")
    public CartResponse addItemToCart(Authentication authentication, @Valid @RequestBody CartItemRequest request) {
        return cartService.addItem(authentication.getName(), request.productId(), request.quantity());
    }

    @PutMapping("/items/{productId}")
    public CartResponse updateItemQuantity(
            Authentication authentication,
            @PathVariable Long productId,
            @Valid @RequestBody UpdateQuantityRequest request) {
        return cartService.updateItemQuantity(
                authentication.getName(),
                productId,
                request.quantity());
    }

    @DeleteMapping("/items/{productId}")
    public CartResponse removeItem(Authentication authentication, @PathVariable Long productId) {
        return cartService.removeItem(authentication.getName(), productId);
    }

    @DeleteMapping
    public void clearCart(Authentication authentication) {
        cartService.clearCart(authentication.getName());
    }

}
