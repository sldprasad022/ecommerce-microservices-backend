package com.techpixe.payment.serviceImpl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techpixe.payment.dto.request.CreatePaymentRequest;
import com.techpixe.payment.dto.request.RefundPaymentRequest;
import com.techpixe.payment.dto.request.UpdatePaymentStatusRequest;
import com.techpixe.payment.dto.response.OrderPaymentDetailsResponse;
import com.techpixe.payment.dto.response.PaymentResponse;
import com.techpixe.payment.entity.Payment;
import com.techpixe.payment.enums.PaymentStatus;
import com.techpixe.payment.exception.PaymentAlreadyCompletedException;
import com.techpixe.payment.exception.PaymentAlreadyRefundedException;
import com.techpixe.payment.exception.PaymentNotFoundException;
import com.techpixe.payment.mapper.PaymentMapper;
import com.techpixe.payment.repository.PaymentRepository;
import com.techpixe.payment.security.UserContext;
import com.techpixe.payment.service.OrderClientService;
import com.techpixe.payment.service.PaymentService;
import com.techpixe.payment.util.PaymentNumberGenerator;

import jakarta.ws.rs.ForbiddenException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepository;
	private final PaymentMapper paymentMapper;
	private final OrderClientService orderClientService;
	private final UserContext userContext;

	@Override
	public PaymentResponse createPayment(CreatePaymentRequest request) {

		log.info("Creating payment for Order : {}", request.getOrderId());

		OrderPaymentDetailsResponse order = fetchOrder(request.getOrderId());

		validatePayment(order);

		Payment payment = buildPayment(request, order);

		payment = savePayment(payment);

		updateOrderPaymentStatus(order.getOrderId());

		log.info("Payment created successfully : {}", payment.getPaymentNumber());

		return paymentMapper.toResponse(payment);
	}

	private OrderPaymentDetailsResponse fetchOrder(Long orderId) {

		return orderClientService.getOrderPaymentDetails(orderId);
	}

	private void validatePayment(OrderPaymentDetailsResponse order) {

		if (!order.getCustomerId().equals(userContext.getUserId())) {
			throw new ForbiddenException("You are not authorized to make payment for this order.");
		}

		if (order.getPaymentStatus() == PaymentStatus.SUCCESS) {
			throw new PaymentAlreadyCompletedException("Payment already completed for this order.");
		}
	}

	private Payment buildPayment(CreatePaymentRequest request, OrderPaymentDetailsResponse order) {

		Payment payment = new Payment();

		payment.setOrderId(order.getOrderId());

		payment.setCustomerId(order.getCustomerId());

		payment.setAmount(order.getTotalAmount());

		payment.setPaymentMethod(request.getPaymentMethod());

		payment.setPaymentStatus(PaymentStatus.SUCCESS);

		return payment;

	}

	private Payment savePayment(Payment payment) {

		payment = paymentRepository.save(payment);

		payment.setPaymentNumber(PaymentNumberGenerator.generate(payment.getId()));

		payment.setTransactionId(UUID.randomUUID().toString());

		return paymentRepository.save(payment);
	}

	private void updateOrderPaymentStatus(Long orderId) {

		UpdatePaymentStatusRequest request = new UpdatePaymentStatusRequest();

		request.setPaymentStatus(PaymentStatus.SUCCESS);

		orderClientService.updatePaymentStatus(orderId, request);
	}

	// ---------------------------------------------------------------

	@Override
	@Transactional(readOnly = true)
	public PaymentResponse getPayment(Long paymentId) {

		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment not found : " + paymentId));

		if (userContext.isUser() && !payment.getCustomerId().equals(userContext.getUserId())) {

			throw new ForbiddenException("You are not authorized to view this payment.");
		}

		return paymentMapper.toResponse(payment);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<PaymentResponse> getMyPayments(int page, int size) {

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

		Page<Payment> result = paymentRepository.findByCustomerId(userContext.getUserId(), pageable);

		return result.map(paymentMapper::toResponse);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<PaymentResponse> getAllPayments(int page, int size) {

		validateAdminAccess();

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

		Page<Payment> result = paymentRepository.findAll(pageable);

		return result.map(paymentMapper::toResponse);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<PaymentResponse> getPaymentsByStatus(PaymentStatus paymentStatus, int page, int size) {

		validateAdminAccess();

		Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

		Page<Payment> result = paymentRepository.findByPaymentStatus(paymentStatus, pageable);

		return result.map(paymentMapper::toResponse);
	}

	@Override
	public void refundPayment(Long paymentId, RefundPaymentRequest request) {

		validateAdminAccess();

		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment not found : " + paymentId));

		if (payment.getPaymentStatus() == PaymentStatus.REFUNDED) {
			throw new PaymentAlreadyRefundedException("Payment already refunded.");
		}

		payment.setPaymentStatus(PaymentStatus.REFUNDED);

		paymentRepository.save(payment);

		UpdatePaymentStatusRequest updateRequest = new UpdatePaymentStatusRequest();

		updateRequest.setPaymentStatus(PaymentStatus.REFUNDED);

		orderClientService.updatePaymentStatus(payment.getOrderId(), updateRequest);
	}

	private void validateAdminAccess() {

		if (userContext.isUser()) {
			throw new ForbiddenException("You are not authorized to perform this operation.");
		}
	}

}
