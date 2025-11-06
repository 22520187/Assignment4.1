package com.example.purchasys.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.purchasys.config.PasswordEncoderConfig;
import com.example.purchasys.dto.auth.RegisterRequest;
import com.example.purchasys.entity.Users;
import com.example.purchasys.mapper.UserMapper;
import com.example.purchasys.repository.UsersRepository;
import com.example.purchasys.service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService{

    private final UsersRepository userRepository;
    private final PasswordEncoderConfig passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public Users createUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        Users user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.passwordEncoder().encode(request.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public Optional<Users> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
