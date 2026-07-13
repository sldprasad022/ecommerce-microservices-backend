package com.techpixe.payment.service;

import org.springframework.data.domain.Page;

import com.techpixe.payment.dto.request.CreatePaymentRequest;
import com.techpixe.payment.dto.request.RefundPaymentRequest;
import com.techpixe.payment.dto.response.PaymentResponse;
import com.techpixe.payment.enums.PaymentStatus;

public interface PaymentService {

	PaymentResponse createPayment(CreatePaymentRequest request);

	PaymentResponse getPayment(Long paymentId);

	Page<PaymentResponse> getMyPayments(int page, int size);

	Page<PaymentResponse> getAllPayments(int page, int size);

	Page<PaymentResponse> getPaymentsByStatus(PaymentStatus paymentStatus, int page, int size);

	void refundPayment(Long paymentId, RefundPaymentRequest request);
}