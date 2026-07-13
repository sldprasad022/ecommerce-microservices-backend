package com.techpixe.payment.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RefundPaymentRequest {

    @NotBlank(message = "Refund reason is required")
    private String reason;

}