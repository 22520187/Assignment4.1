package com.example.purchasys.service.impl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import com.example.purchasys.security.UserPrincipal;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.purchasys.dto.auth.LoginRequest;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.entity.Users;
import com.example.purchasys.service.AuthService;
import com.example.purchasys.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @Override
    public Users register(RegisterRequest request) {
        return userService.createUser(request);
    }

    @Override
    public Users login(LoginRequest request, HttpServletRequest httpRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        SecurityContext securityContext = SecurityContextHolder.getContext();
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        return userService.findByEmail(userPrincipal.getEmail())
        .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
    }
}
