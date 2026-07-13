package com.techpixe.payment.exception;

public class PaymentAlreadyCompletedException extends RuntimeException {

	public PaymentAlreadyCompletedException(String message) {
		super(message);
	}

}