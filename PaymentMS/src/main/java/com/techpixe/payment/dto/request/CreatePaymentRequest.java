package com.techpixe.payment.dto.request;

import com.techpixe.payment.enums.PaymentMethod;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePaymentRequest {

	@NotNull(message = "Order Id is required")
	private Long orderId;

	@NotNull(message = "Payment Method is required")
	private PaymentMethod paymentMethod;

}