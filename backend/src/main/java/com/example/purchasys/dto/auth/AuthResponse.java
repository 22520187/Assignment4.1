package com.example.purchasys.dto.auth;

import com.example.purchasys.entity.Users;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Authentication response")
public class AuthResponse {
    
    @Schema(description = "User ID", example = "1")
    private Long id;

    @Schema(description = "User email", example = "user@example.com")
    private String email;

    @Schema(description = "User full name", example = "John Doe")
    private String fullName;

    @Schema(description = "User phone number", example = "0123456789")
    private String phoneNumber;
    
    @Schema(description = "User avatar URL")
    private String avatarUrl;

    @Schema(description = "User role", example = "USER")
    private Users.Role userRole;

    public static AuthResponse fromEntity(Users user) {
        return AuthResponse.builder()
            .id(user.getUserId())
            .email(user.getEmail())
            .fullName(user.getFullName())
            .phoneNumber(user.getPhone())
            .avatarUrl(user.getAvatarImageUrl())
            .userRole(user.getRole())
            .build();
    }
}
