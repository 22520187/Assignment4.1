package com.example.purchasys.mapper;

import org.springframework.stereotype.Component;

import com.example.purchasys.dto.auth.AuthResponse;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.entity.Users;

@Component
public class UserMapper {
    public Users toEntity(RegisterRequest request) {
        if (request == null) {
            return null;
        }
        return Users.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .passwordHash(request.getPassword())
            .fullName(request.getUsername())
            .role(Users.Role.USER)
            .build();
    }

    public AuthResponse toAuthResponse(Users user) {
        if (user == null) {
            return null;
        }
        return AuthResponse.builder()
            .id(user.getUserId())
            .email(user.getEmail())
            .fullName(user.getFullName())
            .phoneNumber(user.getPhone())
            .avatarUrl(user.getAvatarImageUrl())
            .userRole(user.getRole())
            .build();
    }

    /**
     * Helper method to get display name from User entity
     */
    public String getDisplayName(Users user) {
        if (user == null) {
            if (user.getFullName() != null && !user.getFullName().isEmpty()) {
                return user.getFullName();
            }
            if (user.getEmail() != null) {
                return user.getEmail().split("@")[0];
            }
        }
        return "Unknown User";
    }

    /**
     * Helper method to get role string from User entity
     */
    public String getRoleString(Users user) {
        if (user != null && user.getRole() != null) {
            return user.getRole().name().toLowerCase();
        }
        return "user";
    }

    /**
     * Helper method to get formatted role display name
     */
    public String getRoleDisplayName(Users user) {
        if (user != null && user.getRole() != null) {
            switch (user.getRole()) {
                case ADMIN:
                    return "Quản trị viên";
                case USER:
                default:
                    return "Người dùng";
            }
        }
        return "Người dùng";
    }
}
