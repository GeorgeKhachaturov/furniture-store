package com.gk.furniture_store.repository;

import com.gk.furniture_store.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserEmailIgnoreCase(String email);
}
