package com.scalable.lab06.controller;

import com.scalable.lab06.dto.AuthResponse;
import com.scalable.lab06.dto.LoginRequest;
import com.scalable.lab06.dto.RegisterRequest;
import com.scalable.lab06.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // TODO: POST /register
    // - Accepts @RequestBody RegisterRequest
    // - Calls authService.register(request)
    // - Returns ResponseEntity.ok(result)
    // - No try-catch needed — AuthService throws ResponseStatusException(409) for duplicate email

    // TODO: POST /login
    // - Accepts @RequestBody LoginRequest
    // - Calls authService.login(request)
    // - Returns ResponseEntity.ok(result)
    // - No try-catch needed — AuthService throws ResponseStatusException(401) for invalid credentials
}
