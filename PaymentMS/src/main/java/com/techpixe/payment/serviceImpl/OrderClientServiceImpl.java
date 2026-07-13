package com.techpixe.payment.serviceImpl;

import org.springframework.stereotype.Service;

import com.techpixe.payment.client.OrderClient;
import com.techpixe.payment.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.payment.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.payment.exception.OrderServiceUnavailableException;
import com.techpixe.payment.service.OrderClientService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderClientServiceImpl implements OrderClientService {

	private final OrderClient orderClient;

	@Override
	@Retry(name = "order-service")
	@CircuitBreaker(name = "order-service", fallbackMethod = "getOrderFallback")
	public OrderPaymentDetailsResponse getOrderPaymentDetails(Long orderId) {

		return orderClient.getOrderPaymentDetails(orderId);
	}

	@Override
	@Retry(name = "order-service")
	@CircuitBreaker(name = "order-service", fallbackMethod = "updatePaymentStatusFallback")
	public void updatePaymentStatus(Long orderId, UpdatePaymentStatusRequest request) {

		orderClient.updatePaymentStatus(orderId, request);
	}

	// =======================================================

	public OrderPaymentDetailsResponse getOrderFallback(Long orderId, Exception ex) {

		throw new OrderServiceUnavailableException("Order Service is currently unavailable. Please try again later.");
	}

	public void updatePaymentStatusFallback(Long orderId, UpdatePaymentStatusRequest request, Exception ex) {

		throw new OrderServiceUnavailableException(
				"Unable to update payment status because Order Service is unavailable.");
	}

}