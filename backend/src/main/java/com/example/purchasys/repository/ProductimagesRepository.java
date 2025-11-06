package com.example.purchasys.repository;

import com.example.purchasys.entity.Productimages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductimagesRepository extends JpaRepository<Productimages, Long> {
    List<Productimages> findByProductProductId(Long productId);
    List<Productimages> findByProductProductIdAndIsPrimary(Long productId, String isPrimary);
}

