package com.example.purchasys.repository;

import com.example.purchasys.entity.Carts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartsRepository extends JpaRepository<Carts, Long> {
    Optional<Carts> findByUserUserId(Long userId);
    boolean existsByUserUserId(Long userId);
}

