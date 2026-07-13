package com.techpixe.payment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.techpixe.payment.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.payment.dto.response.OrderPaymentDetailsResponse;

@FeignClient(name = "order-ms")
public interface OrderClient {

	@GetMapping("/internal/v1/orders/{orderId}")
	OrderPaymentDetailsResponse getOrderPaymentDetails(@PathVariable Long orderId);

	@PatchMapping("/internal/v1/orders/{orderId}/payment-status")
	void updatePaymentStatus(@PathVariable Long orderId, @RequestBody UpdatePaymentStatusRequest request);

}