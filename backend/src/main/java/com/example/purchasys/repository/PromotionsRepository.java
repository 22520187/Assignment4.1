package com.example.purchasys.repository;

import com.example.purchasys.entity.Promotions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromotionsRepository extends JpaRepository<Promotions, Long> {
    Optional<Promotions> findByPromotionCode(String promotionCode);
    boolean existsByPromotionCode(String promotionCode);
    List<Promotions> findByStartDateLessThanEqualAndEndDateGreaterThanEqual(Date startDate, Date endDate);
}

