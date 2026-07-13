package com.techpixe.payment.dto.response;

import java.math.BigDecimal;

import com.techpixe.payment.enums.PaymentStatus;

import lombok.Data;

@Data
public class OrderPaymentDetailsResponse {

    private Long orderId;

    private Long customerId;

    private BigDecimal totalAmount;

    private PaymentStatus paymentStatus;

}