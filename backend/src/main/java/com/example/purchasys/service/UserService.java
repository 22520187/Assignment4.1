package com.example.purchasys.service;

import java.util.Optional;

import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.entity.Users;

public interface UserService {
    Users createUser(RegisterRequest request);
    Optional<Users> findByEmail(String email);
    boolean existsByEmail(String email);
}
