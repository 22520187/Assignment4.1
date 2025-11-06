package com.example.purchasys.repository;

import com.example.purchasys.entity.Brands;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandsRepository extends JpaRepository<Brands, Long> {
    Optional<Brands> findByBrandName(String brandName);
    boolean existsByBrandName(String brandName);
}

