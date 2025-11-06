package com.example.purchasys.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.purchasys.dto.admin.user.UserResponse;
import com.example.purchasys.dto.admin.user.UserStatsRespond;
import com.example.purchasys.dto.common.ApiResponse;
import com.example.purchasys.service.AdminUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin User", description = "Admin user management APIs")
public class AdminUserController {
    private final AdminUserService adminUserService;

    @GetMapping("/stats")
    @Operation(summary = "Get user stats")
    public ResponseEntity<ApiResponse<UserStatsRespond>> getUserStats() {
        try {
            UserStatsRespond stats = adminUserService.getUserStats();
            return ResponseEntity.ok(ApiResponse.success("User stats fetched successfully", stats));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch user stats" + e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Get all users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        try {
            List<UserResponse> users = adminUserService.getAllUsers();
            return ResponseEntity.ok(ApiResponse.success("All users fetched successfully", users));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch all users" + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        try {
            UserResponse user = adminUserService.getUserById(id);
            return ResponseEntity.ok(ApiResponse.success("User fetched successfully", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch user" + e.getMessage()));
        }
    }

    @PatchMapping("/{id}/toggle-status")
    @Operation(summary = "Toggle user status")
    public ResponseEntity<ApiResponse<UserResponse>> toggleUserStatus(@PathVariable Long id) {
        try {
            UserResponse user = adminUserService.toggleUserStatus(id);
            String message = user.getEnabled() ? "User enabled successfully" : "User disabled successfully";
            return ResponseEntity.ok(ApiResponse.success(message, user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to toggle user status" + e.getMessage()));
        }
    }
}
