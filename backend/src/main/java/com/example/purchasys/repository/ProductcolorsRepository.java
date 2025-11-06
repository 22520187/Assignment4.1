package com.example.purchasys.repository;

import com.example.purchasys.entity.Productcolors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductcolorsRepository extends JpaRepository<Productcolors, Long> {
    List<Productcolors> findByProductProductId(Long productId);
}

