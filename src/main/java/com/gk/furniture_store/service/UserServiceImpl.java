package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.RegisterRequest;
import com.gk.furniture_store.dto.UserResponse;
import com.gk.furniture_store.entity.User;
import com.gk.furniture_store.entity.UserRole;
import com.gk.furniture_store.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        String hashedPassword = passwordEncoder.encode(request.password());
        User newUser = new User(
                request.email(),
                request.name(),
                request.lastName(),
                hashedPassword,
                UserRole.USER
                );

        userRepository.save(newUser);

        return new UserResponse(
                newUser.getId(),
                newUser.getName(),
                newUser.getLastName(),
                newUser.getEmail()
        );
    }
}
