package com.example.purchasys.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cartdetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cartdetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cartdetailid")
    private Long cartDetailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cartid", nullable = false)
    private Carts cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productcolorid", nullable = false)
    private Productcolors productColor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productid", nullable = false)
    private Products product;

    @Column(name = "quantity", nullable = false)
    private Long quantity;
}
