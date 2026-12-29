package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.RegisterRequest;
import com.gk.furniture_store.dto.UserResponse;

public interface UserService {
    UserResponse register(RegisterRequest request);
}
