package com.example.purchasys.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "productpromotions")
@IdClass(Productpromotions.ProductPromotionId.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Productpromotions {

    @Id
    @Column(name = "productid")
    private Long productId;

    @Id
    @Column(name = "promotionid")
    private Long promotionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productid", insertable = false, updatable = false)
    private Products product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "promotionid", insertable = false, updatable = false)
    private Promotions promotion;

    public Productpromotions(Long productId, Long promotionId) {
        this.productId = productId;
        this.promotionId = promotionId;
    }

    // Custom setters to sync IDs
    public void setProduct(Products product) {
        this.product = product;
        if (product != null) {
            this.productId = product.getProductId();
        }
    }

    public void setPromotion(Promotions promotion) {
        this.promotion = promotion;
        if (promotion != null) {
            this.promotionId = promotion.getPromotionId();
        }
    }

    // Composite Key Class
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode
    public static class ProductPromotionId implements Serializable {
        private Long productId;
        private Long promotionId;
    }
}
