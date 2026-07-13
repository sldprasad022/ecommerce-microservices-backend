package com.techpixe.payment.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.payment.enums.PaymentMethod;
import com.techpixe.payment.enums.PaymentStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "payments",
        indexes = {
                @Index(name = "idx_payment_number", columnList = "payment_number"),
                @Index(name = "idx_order_id", columnList = "order_id"),
                @Index(name = "idx_customer_id", columnList = "customer_id"),
                @Index(name = "idx_transaction_id", columnList = "transaction_id"),
                @Index(name = "idx_payment_status", columnList = "payment_status")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_number", unique = true)
    private String paymentNumber;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus;

    @Column(name = "transaction_id", unique = true)
    private String transactionId;

    @Column(nullable = false, updatable = false)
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