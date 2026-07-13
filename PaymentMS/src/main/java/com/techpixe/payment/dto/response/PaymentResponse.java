package com.techpixe.payment.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.payment.enums.PaymentMethod;
import com.techpixe.payment.enums.PaymentStatus;

import lombok.Data;

@Data
public class PaymentResponse {

    private String paymentNumber;

    private Long orderId;

    private Long customerId;

    private BigDecimal amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private String transactionId;

    private LocalDateTime createdAt;

}