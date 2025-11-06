package com.example.purchasys.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderid")
    private Long orderId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userid", nullable = false)
    private Users user;

    @Column(name = "orderdate", nullable = false)
    private Timestamp orderDate;

    @Column(name = "totalamount", precision = 18, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "paymentmethod", length = 50)
    private String paymentMethod;

    @Column(name = "shippingaddress", columnDefinition = "TEXT")
    private String shippingAddress;

    @Column(name = "fullname", length = 100)
    private String fullName;

    @Column(name = "phone", length = 20)
    private String phone;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Orderdetails> orderDetails = new ArrayList<>();
}
