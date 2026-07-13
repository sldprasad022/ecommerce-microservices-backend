package com.techpixe.order.dto.request;

import com.techpixe.order.enums.PaymentStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdatePaymentStatusRequest {
	@NotNull
    private PaymentStatus paymentStatus;
}
