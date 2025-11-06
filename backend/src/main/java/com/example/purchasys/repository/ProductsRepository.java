package com.example.purchasys.repository;

import com.example.purchasys.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductsRepository extends JpaRepository<Products, Long> {
    List<Products> findByCategoryCategoryId(Long categoryId);
    List<Products> findByBrandBrandId(Long brandId);
    List<Products> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT p FROM Products p WHERE p.category.categoryId = :categoryId AND p.brand.brandId = :brandId")
    List<Products> findByCategoryAndBrand(@Param("categoryId") Long categoryId, @Param("brandId") Long brandId);
}

