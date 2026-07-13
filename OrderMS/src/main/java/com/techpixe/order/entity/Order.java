package com.techpixe.order.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.order.enums.OrderStatus;
import com.techpixe.order.enums.PaymentStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders",
       indexes = {
               @Index(name = "idx_order_number", columnList = "order_number"),
               @Index(name = "idx_customer_id", columnList = "customer_id"),
               @Index(name = "idx_product_code", columnList = "product_code"),
               @Index(name = "idx_order_status", columnList = "order_status")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number",unique = true)
    private String orderNumber;

    @Column(name = "customer_id",nullable = false)
    private Long customerId;

    @Column(name = "product_code",nullable = false)
    private String productCode;

    @Column(name = "product_name",nullable = false)
    private String productName;

    @Column(nullable = false,precision = 12,scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false,precision = 12,scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status",nullable = false)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status",nullable = false)
    private PaymentStatus paymentStatus;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
