package com.techpixe.order.dto.response;

import java.math.BigDecimal;

import com.techpixe.order.enums.PaymentStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderPaymentDetailsResponse {

    private Long orderId;

    private Long customerId;

    private BigDecimal totalAmount;

    private PaymentStatus paymentStatus;

}