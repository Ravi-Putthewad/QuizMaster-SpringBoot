package com.Quiz.services;

import com.Quiz.dto.AuthResponse;
import com.Quiz.entities.User;
import com.Quiz.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Simple in-memory token store for demo; map token -> userId
    private final Map<String, Long> tokenStore = new HashMap<>();

    public AuthResponse register(String username, String email, String password) {
        if (userRepo.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepo.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already used");
        }
        User u = User.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordEncoder.encode(password))
                .role("USER")
                .build();
        userRepo.save(u);
        String token = createTokenForUser(u.getId());
        return new AuthResponse(token, u.getId(), u.getUsername());
    }

    public AuthResponse login(String username, String password) {
        User u = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(password, u.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = createTokenForUser(u.getId());
        return new AuthResponse(token, u.getId(), u.getUsername());
    }

    private String createTokenForUser(Long userId) {
        String token = UUID.randomUUID().toString();
        tokenStore.put(token, userId);
        return token;
    }

    public Optional<Long> getUserIdFromToken(String token) {
        return Optional.ofNullable(tokenStore.get(token));
    }
}
