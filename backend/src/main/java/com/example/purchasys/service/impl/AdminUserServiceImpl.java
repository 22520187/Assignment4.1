package com.example.purchasys.service.impl;

import com.example.purchasys.dto.admin.user.UserResponse;
import com.example.purchasys.dto.admin.user.UserStatsRespond;
import com.example.purchasys.entity.Users;
import com.example.purchasys.mapper.AdminUserMapper;
import com.example.purchasys.repository.OrdersRepository;
import com.example.purchasys.repository.UsersRepository;
import com.example.purchasys.service.AdminUserService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import jakarta.transaction.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminUserServiceImpl implements AdminUserService {
    private final UsersRepository usersRepository;
    private final OrdersRepository ordersRepository;
    private final AdminUserMapper adminUserMapper;

    @Override
    public UserStatsRespond getUserStats() {
        long totalUsers = usersRepository.count();
        long activeUsers = usersRepository.countByEnabledTrue();
        long disabledUsers = usersRepository.countByEnabledFalse();
        return UserStatsRespond.builder()
            .totalUsers(totalUsers)
            .activeUsers(activeUsers)
            .disabledUsers(disabledUsers)
            .build();
    }

    @Override
    public UserResponse toggleUserStatus(Long userId) {
        Users user = usersRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setEnabled(!user.getEnabled());
        Users updatedUser = usersRepository.save(user);

        long orderCount = ordersRepository.findByUserUserId(updatedUser.getUserId()).size();
        return adminUserMapper.toUserResponse(updatedUser, orderCount);
    }

    @Override
    public UserResponse getUserById(Long userId) {
        Users user = usersRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        long orderCount = ordersRepository.findByUserUserId(user.getUserId()).size();
        return adminUserMapper.toUserResponse(user, orderCount);

    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<Users> users = usersRepository.findAll();
        return users.stream()
            .map(user -> {
                long orderCount = ordersRepository.findByUserUserId(user.getUserId()).size();
                return adminUserMapper.toUserResponse(user, orderCount);
            })
            .collect(Collectors.toList());
    }
}
