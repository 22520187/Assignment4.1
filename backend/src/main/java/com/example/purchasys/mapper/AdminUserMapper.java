package com.example.purchasys.mapper;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.stereotype.Component;

import com.example.purchasys.dto.admin.user.UserResponse;
import com.example.purchasys.entity.Users;

@Component
public class AdminUserMapper {
    public UserResponse toUserResponse(Users user, long orderCount) {
        LocalDateTime createdAt = user.getCreatedAt() != null
                ? user.getCreatedAt().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()
                : null;
        return UserResponse.builder()
                .id(user.getUserId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .phone(user.getPhone())
                .orderCount(orderCount)
                .role(user.getRole())
                .createdAt(createdAt)
                .enabled(user.getEnabled() != null ? user.getEnabled() : true)
                .avatarUrl(user.getAvatarImageUrl())
                .build();
    }
}
