package com.example.purchasys.service;

import com.example.purchasys.dto.auth.LoginRequest;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.entity.Users;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    
    Users register(RegisterRequest request);

    Users login(LoginRequest request, HttpServletRequest httpRequest);

    void logout(HttpServletRequest request);
}
