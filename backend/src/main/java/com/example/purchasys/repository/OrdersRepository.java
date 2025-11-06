package com.example.purchasys.repository;

import com.example.purchasys.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {
    List<Orders> findByUserUserId(Long userId);
    List<Orders> findByStatus(String status);
    List<Orders> findByUserUserIdAndStatus(Long userId, String status);
}

