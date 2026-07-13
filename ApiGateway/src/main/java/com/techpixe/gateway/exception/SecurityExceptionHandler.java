package com.techpixe.gateway.exception;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.security.web.server.authorization.ServerAccessDeniedHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpixe.gateway.utils.APIResponse;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SecurityExceptionHandler implements ServerAuthenticationEntryPoint, ServerAccessDeniedHandler {

	private final ObjectMapper objectMapper;

	@Override
	public Mono<Void> commence(ServerWebExchange exchange, AuthenticationException ex) {

		return writeResponse(exchange, HttpStatus.UNAUTHORIZED, "Authentication required. Please login.");
	}

	@Override
	public Mono<Void> handle(ServerWebExchange exchange, AccessDeniedException ex) {

		return writeResponse(exchange, HttpStatus.FORBIDDEN, "You do not have permission to access this resource.");
	}

	private Mono<Void> writeResponse(ServerWebExchange exchange, HttpStatus status, String message) {
		exchange.getResponse().setStatusCode(status);
		exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

		APIResponse<Object> response = APIResponse.failure(status.value(), message);

		try {
			byte[] bytes = objectMapper.writeValueAsBytes(response);

			DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
			return exchange.getResponse().writeWith(Mono.just(buffer));
		} catch (Exception ex) {

			return exchange.getResponse().setComplete();
		}
	}
}
