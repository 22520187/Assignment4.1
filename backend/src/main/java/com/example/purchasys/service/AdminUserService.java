package com.example.purchasys.service;

import java.util.List;

import com.example.purchasys.dto.admin.user.UserResponse;
import com.example.purchasys.dto.admin.user.UserStatsRespond;

public interface AdminUserService {
    UserStatsRespond getUserStats();
    UserResponse toggleUserStatus(Long userId);
    UserResponse getUserById(Long userId);
    List<UserResponse> getAllUsers();
}
