package com.techpixe.payment.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.techpixe.payment.dto.request.CreatePaymentRequest;
import com.techpixe.payment.dto.request.RefundPaymentRequest;
import com.techpixe.payment.dto.response.PaymentResponse;
import com.techpixe.payment.enums.PaymentStatus;
import com.techpixe.payment.service.PaymentService;
import com.techpixe.payment.util.APIResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	@PostMapping("/create")
	public ResponseEntity<APIResponse<PaymentResponse>> createPayment(
			@Valid @RequestBody CreatePaymentRequest request) {

		PaymentResponse result = paymentService.createPayment(request);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(APIResponse.success(HttpStatus.CREATED.value(), "Payment completed successfully.", result));
	}

	@GetMapping("/{paymentId}")
	public ResponseEntity<APIResponse<PaymentResponse>> getPayment(@PathVariable Long paymentId) {

		PaymentResponse result = paymentService.getPayment(paymentId);

		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Payment fetched successfully.", result));
	}

	@GetMapping("/my-payments")
	public ResponseEntity<APIResponse<Page<PaymentResponse>>> getMyPayments(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		Page<PaymentResponse> result = paymentService.getMyPayments(page, size);

		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Payments fetched successfully.", result));
	}

	@GetMapping
	public ResponseEntity<APIResponse<Page<PaymentResponse>>> getAllPayments(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		Page<PaymentResponse> result = paymentService.getAllPayments(page, size);

		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Payments fetched successfully.", result));
	}

	@GetMapping("/status/{status}")
	public ResponseEntity<APIResponse<Page<PaymentResponse>>> getPaymentsByStatus(@PathVariable PaymentStatus status,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {

		Page<PaymentResponse> result = paymentService.getPaymentsByStatus(status, page, size);

		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Payments fetched successfully.", result));
	}

	@PutMapping("/{paymentId}/refund")
	public ResponseEntity<APIResponse<Void>> refundPayment(@PathVariable Long paymentId,
			@Valid @RequestBody RefundPaymentRequest request) {

		paymentService.refundPayment(paymentId, request);

		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Payment refunded successfully.", null));
	}

}
