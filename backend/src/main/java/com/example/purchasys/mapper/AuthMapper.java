package com.example.purchasys.mapper;

import org.springframework.stereotype.Component;

import com.example.purchasys.dto.auth.AuthResponse;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.dto.common.ApiResponse;
import com.example.purchasys.entity.Users;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthMapper {
    private final UserMapper userMapper;

    public ApiResponse<AuthResponse> toSuccessResponse(Users user, String message) {
        AuthResponse authResponse = userMapper.toAuthResponse(user);
        return ApiResponse.success(message, authResponse);
    }

    public ApiResponse<AuthResponse> toSuccessResponse(Users user) {
        AuthResponse authResponse = userMapper.toAuthResponse(user);
        return ApiResponse.success(authResponse);
    }

    public ApiResponse<String> toErrorResponse(String message) {
        return ApiResponse.error(message);
    }

    public ApiResponse<AuthResponse> toAuthErrorResponse(String message) {
        return ApiResponse.error(message);
    }

    public ApiResponse<String> toSuccessMessageResponse(String message) {
        return ApiResponse.success(message);
    }

    public Users createUserFromRegisterRequest(RegisterRequest request, String encodedPassword) {
        Users user = userMapper.toEntity(request);
        user.setPasswordHash(encodedPassword);
        return user;
    }
    
}
