package com.example.purchasys.repository;

import com.example.purchasys.entity.Cartdetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartdetailsRepository extends JpaRepository<Cartdetails, Long> {
    List<Cartdetails> findByCartCartId(Long cartId);
    void deleteByCartCartId(Long cartId);
}

