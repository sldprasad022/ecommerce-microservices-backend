package com.techpixe.auth.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.techpixe.auth.utils.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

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

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<APIResponse<?>> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
		return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
				.body(APIResponse.failure(HttpStatus.METHOD_NOT_ALLOWED.value(), ex.getMessage()));
	}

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

	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponse<?>> handleGlobalException(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(APIResponse
				.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Something went wrong.  Please try again later."));
	}

	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<APIResponse<?>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(APIResponse.failure(HttpStatus.CONFLICT.value(), ex.getMessage()));
	}

	@ExceptionHandler(AuthorizationDeniedException.class)
	public ResponseEntity<APIResponse<Object>> handleAuthorizationDeniedException(AuthorizationDeniedException ex) {

		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(APIResponse.failure(HttpStatus.FORBIDDEN.value(),
				"You do not have permission to access this resource."));
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<APIResponse<?>> handleBadCredentialsException(BadCredentialsException ex) {
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(APIResponse.failure(HttpStatus.UNAUTHORIZED.value(), "Invalid email or password"));
	}

}