package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.CartResponse;
import com.gk.furniture_store.entity.*;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.CartItemRepository;
import com.gk.furniture_store.repository.CartRepository;
import com.gk.furniture_store.repository.ProductRepository;
import com.gk.furniture_store.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartServiceImpl(CartItemRepository cartItemRepository, CartRepository cartRepository, UserRepository userRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public CartResponse getCart(String email) {
        Optional<Cart> cart = cartRepository.findByUserEmailIgnoreCase(email);

        if (cart.isPresent()) {
            return toResponse(cart.get());
        }

        return new CartResponse(null, List.of(), BigDecimal.ZERO);
    }

    private Cart getOrCreateCart(String email) {
        return cartRepository.findByUserEmailIgnoreCase(email).orElseGet(() -> {
            Cart cart = new Cart();
            cart.setUser(userRepository.findByEmailIgnoreCase(email)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found!")));
            return cartRepository.save(cart);
        });
    }

    @Override
    @Transactional
    public CartResponse addItem(String email, Long productId, Integer quantity) {
        Cart userCart = getOrCreateCart(email);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        CartItem cartItem = cartItemRepository.findByProductIdAndCartId(productId, userCart.getId())
                        .orElse(null);
        int newQuantity = quantity + (cartItem == null ? 0 : cartItem.getQuantity());

        if (product.getStatus() != Status.ACTIVE || newQuantity > product.getQuantity()) {
            throw new IllegalArgumentException("Product is unavailable or not enough stock");
        }

        if (cartItem == null) {
            CartItem newCartItem = new CartItem(userCart, product, newQuantity);
            userCart.getCartItems().add(newCartItem);
            cartItemRepository.save(newCartItem);
        } else {
            cartItem.setQuantity(newQuantity);
            cartItemRepository.save(cartItem);
        }
        return toResponse(userCart);
    }

    @Override
    @Transactional
    public CartResponse updateItemQuantity(String email, Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!"));

        if (product.getStatus() != Status.ACTIVE || quantity > product.getQuantity()) {
            throw new IllegalArgumentException("Product is unavailable or not enough stock");
        }
        Cart userCart = cartRepository.findByUserEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        // finding cart item that will be updated
        CartItem cartItem = cartItemRepository.findByProductIdAndCartId(productId, userCart.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart Item not found"));

        // updating the quantity for provided product and saving in db
        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);

        return toResponse(userCart);
    }

    @Override
    @Transactional
    public CartResponse removeItem(String email, Long productId) {
        Cart userCart = cartRepository.findByUserEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        CartItem cartItem = cartItemRepository.findByProductIdAndCartId(productId, userCart.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart Item not found"));

        userCart.getCartItems().remove(cartItem);

        return toResponse(userCart);
    }

    @Override
    @Transactional
    public void clearCart(String email) {
        cartRepository.findByUserEmailIgnoreCase(email)
                .ifPresent(cart -> cart.getCartItems().clear());

    }

    // shortcut method for CartResponse
    public CartResponse toResponse(Cart cart) {
        List<CartResponse.CartItem> cartItems = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (CartItem item : cart.getCartItems()) {
            Product product = item.getProduct();
            BigDecimal lineTotal = product.getSellingPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            cartItems.add(new CartResponse.CartItem(product.getId(), product.getName(),
                    product.getSellingPrice(), item.getQuantity(), lineTotal));

            totalPrice = totalPrice.add(lineTotal);
        }

        return new CartResponse(cart.getId(), cartItems, totalPrice);
    }
}
