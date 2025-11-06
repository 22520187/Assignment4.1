package com.example.purchasys.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Entity
@Table(name = "productimages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Productimages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "imageid")
    private Long imageId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productid", nullable = false)
    private Products product;

    @Column(name = "imageurl", nullable = false, length = 255)
    private String imageUrl;

    @Column(name = "isprimary", length = 10)
    private String isPrimary;

    @Column(name = "createdat")
    private Timestamp createdAt;
}
