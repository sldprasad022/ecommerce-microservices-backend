package com.techpixe.payment.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.techpixe.payment.util.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<APIResponse<?>> handleValidationException(MethodArgumentNotValidException ex) {

		Map<String, String> errors = new LinkedHashMap<>();

		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			errors.put(error.getField(), error.getDefaultMessage());
		}

		return ResponseEntity.badRequest()
				.body(APIResponse.failure(HttpStatus.BAD_REQUEST.value(), "Validation Failed", errors));
	}

	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<APIResponse<?>> handlePaymentNotFoundException(PaymentNotFoundException ex) {

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(APIResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
	}

	@ExceptionHandler(PaymentAlreadyCompletedException.class)
	public ResponseEntity<APIResponse<?>> handlePaymentAlreadyCompletedException(PaymentAlreadyCompletedException ex) {

		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(APIResponse.failure(HttpStatus.CONFLICT.value(), ex.getMessage()));
	}

	@ExceptionHandler(PaymentAlreadyRefundedException.class)
	public ResponseEntity<APIResponse<?>> handlePaymentAlreadyRefundedException(PaymentAlreadyRefundedException ex) {

		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(APIResponse.failure(HttpStatus.CONFLICT.value(), ex.getMessage()));
	}

	@ExceptionHandler(ForbiddenException.class)
	public ResponseEntity<APIResponse<?>> handleForbiddenException(ForbiddenException ex) {

		return ResponseEntity.status(HttpStatus.FORBIDDEN)
				.body(APIResponse.failure(HttpStatus.FORBIDDEN.value(), ex.getMessage()));
	}

	@ExceptionHandler(OrderServiceUnavailableException.class)
	public ResponseEntity<APIResponse<Void>> handleOrderServiceUnavailable(OrderServiceUnavailableException ex) {

		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body(APIResponse.failure(HttpStatus.SERVICE_UNAVAILABLE.value(), ex.getMessage()));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponse<?>> handleException(Exception ex) {

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(APIResponse.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage()));
	}

}