package com.techpixe.payment.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.payment.entity.Payment;
import com.techpixe.payment.enums.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	Optional<Payment> findTopByOrderByIdDesc();

	Optional<Payment> findByPaymentNumber(String paymentNumber);

	Optional<Payment> findByOrderId(Long orderId);

	Page<Payment> findByCustomerId(Long customerId, Pageable pageable);

	Page<Payment> findByPaymentStatus(PaymentStatus paymentStatus, Pageable pageable);

}