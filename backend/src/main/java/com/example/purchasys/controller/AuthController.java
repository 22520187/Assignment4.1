package com.example.purchasys.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.purchasys.dto.auth.AuthResponse;
import com.example.purchasys.dto.auth.LoginRequest;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.dto.common.ApiResponse;
import com.example.purchasys.entity.Users;
import com.example.purchasys.mapper.AuthMapper;
import com.example.purchasys.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "Authentication management APIs")
public class AuthController {
    private final AuthService authService;
    private final AuthMapper authMapper;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        try {
            Users user = authService.register(request);
            return ResponseEntity.ok(authMapper.toSuccessResponse(user, "User registered successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(authMapper.toAuthErrorResponse(e.getMessage()));
        }
    }

    @PostMapping("/login")
    @Operation(summary = "User Login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request, HttpServletRequest httpRequest, HttpServletResponse response) {
        try {
            Users user = authService.login(request, httpRequest);
            Cookie loginCookie = new Cookie("LOGGED_IN", "true");
            loginCookie.setPath("/");
            loginCookie.setHttpOnly(false); // Allow frontend JS to read if needed
            loginCookie.setMaxAge(7 * 24 * 60 * 60); // 7 ngày
            response.addCookie(loginCookie);
            return ResponseEntity.ok(authMapper.toSuccessResponse(user, "Login successful"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(authMapper.toAuthErrorResponse("Invalid email or password"));
        }
    }

    @PostMapping("/logout")
    @Operation(summary = "User Logout")
    public ResponseEntity<ApiResponse<String>> logout(HttpServletRequest request, HttpServletResponse response) {
        log.info("User logout request received");
        Cookie loginCookie = new Cookie("LOGGED_IN", "");
        loginCookie.setPath("/");
        loginCookie.setMaxAge(0);
        response.addCookie(loginCookie);
        authService.logout(request);
        return ResponseEntity.ok(authMapper.toSuccessMessageResponse("Logout successful"));   
    }
}
