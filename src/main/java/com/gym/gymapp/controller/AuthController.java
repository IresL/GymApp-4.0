package com.gym.gymapp.controller;

import com.gym.gymapp.dto.AuthRequestDto;
import com.gym.gymapp.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequestDto request) {
        logger.info("Login attempt for user: {}", request.getUsername());
        boolean ok = authService.authenticate(request.getUsername(), request.getPassword());
        if (ok) return ResponseEntity.ok().body(java.util.Map.of("status", "ok"));
        return ResponseEntity.status(401).body(java.util.Map.of("status","error","message","Invalid credentials"));
    }
}
