package com.example.purchasys.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productcolors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Productcolors {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productcolorid")
    private Long productColorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productid", nullable = false)
    private Products product;

    @Column(name = "color", length = 50)
    private String color;

    @Column(name = "colorcode", length = 20)
    private String colorCode;

    @Column(name = "stockquantity")
    private Long stockQuantity;
}
