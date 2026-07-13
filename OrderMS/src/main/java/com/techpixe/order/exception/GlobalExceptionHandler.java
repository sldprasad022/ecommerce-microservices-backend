package com.techpixe.order.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.techpixe.order.util.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 1 Validation
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<APIResponse<?>> handleValidationExceptions(MethodArgumentNotValidException ex) {

		List<Map<String, String>> errorList = new ArrayList<>();

		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			Map<String, String> err = new HashMap<>();
			err.put("field", error.getField());
			err.put("message", error.getDefaultMessage());
			errorList.add(err);
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(APIResponse.failure(HttpStatus.BAD_REQUEST.value(), "Validation Failed", errorList));
	}

	// 2️ Invalid HTTP method (e.g., POST used instead of GET)
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<APIResponse<?>> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
		return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
				.body(APIResponse.failure(HttpStatus.METHOD_NOT_ALLOWED.value(), ex.getMessage()));
	}

	// 3️ Invalid URL or endpoint
	@ExceptionHandler(NoHandlerFoundException.class)
	public ResponseEntity<APIResponse<?>> handleNotFound(NoHandlerFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(APIResponse.failure(HttpStatus.NOT_FOUND.value(), "URL does not exist"));
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<APIResponse<?>> handleResponseStatusException(ResponseStatusException ex) {
		return ResponseEntity.status(ex.getStatusCode())
				.body(APIResponse.failure(ex.getStatusCode().value(), ex.getReason()));
	}

	@ExceptionHandler(ProductServiceUnavailableException.class)
	public ResponseEntity<APIResponse<?>> handleProductServiceUnavailableException(
			ProductServiceUnavailableException ex) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body(APIResponse.failure(HttpStatus.SERVICE_UNAVAILABLE.value(), ex.getMessage()));
	}

	@ExceptionHandler(InsufficientStockException.class)
	public ResponseEntity<APIResponse<?>> handlesInsufficientStockException(InsufficientStockException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(APIResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
	}

	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<APIResponse<?>> handlesOrderNotFoundException(OrderNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(APIResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
	}

	@ExceptionHandler(OrderCannotBeCancelledException.class)
	public ResponseEntity<APIResponse<?>> handleOrderCannotBeCancelledException(OrderCannotBeCancelledException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(APIResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
	}

	@ExceptionHandler(ForbiddenException.class)
	public ResponseEntity<APIResponse<Object>> handleForbiddenException(ForbiddenException ex) {
		return ResponseEntity.status(HttpStatus.FORBIDDEN)
				.body(APIResponse.failure(HttpStatus.FORBIDDEN.value(), ex.getMessage()));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponse<?>> handleGlobalException(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(APIResponse
				.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Something went wrong.  Please try again later."));
	}

}