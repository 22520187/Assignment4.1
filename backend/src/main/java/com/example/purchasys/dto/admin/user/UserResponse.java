package com.example.purchasys.dto.admin.user;

import java.time.LocalDateTime;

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
@Schema(description = "User response")
public class UserResponse {

    @Schema(description = "User ID", example = "1")
    private Long id;

    @Schema(description = "User email", example = "user@example.com")
    private String email;

    @Schema(description = "User full name", example = "John Doe")
    private String fullName;

    @Schema(description = "User username", example = "john_doe")
    private String username;

    @Schema(description = "User phone number", example = "0123456789")
    private String phone;

    @Schema(description = "User total orders", example = "100")
    private Long orderCount;

    @Schema(description = "User role", example = "USER")
    private Users.Role role;

    @Schema(description = "User created at", example = "2021-01-01")
    private LocalDateTime createdAt;

    @Schema(description = "User Status", example = "true")
    private Boolean enabled;

    @Schema(description = "User avatar URL")
    private String avatarUrl;

}
