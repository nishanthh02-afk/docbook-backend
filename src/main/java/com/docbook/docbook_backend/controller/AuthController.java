package com.docbook.docbook_backend.controller;

import com.docbook.docbook_backend.dto.request.LoginRequest;
import com.docbook.docbook_backend.dto.request.RegisterRequest;
import com.docbook.docbook_backend.dto.response.AuthResponse;
import com.docbook.docbook_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}