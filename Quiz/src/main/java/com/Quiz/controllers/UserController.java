package com.Quiz.controllers;

import com.Quiz.entities.Attempt;
import com.Quiz.services.AttemptService;
import com.Quiz.services.AuthService;
import com.Quiz.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired private AuthService authService;
    @Autowired private AttemptService attemptService;
    @Autowired private UserRepo userRepo;

    // Get current user's attempts
    @GetMapping("/me/attempts")
    public ResponseEntity<List<Attempt>> myAttempts(@RequestHeader("X-Auth-Token") String token) {
        Long userId = authService.getUserIdFromToken(token).orElseThrow(() -> new RuntimeException("Unauthorized"));
        List<Attempt> attempts = attemptService.attemptsByUser(userId);
        return ResponseEntity.ok(attempts);
    }
}