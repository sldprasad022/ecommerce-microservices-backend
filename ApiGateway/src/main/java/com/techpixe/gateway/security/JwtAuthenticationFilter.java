package com.techpixe.gateway.security;

import java.nio.charset.StandardCharsets;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.techpixe.gateway.utils.APIResponse;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

	private final JwtService jwtService;

	private final ObjectMapper objectMapper;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

		String path = exchange.getRequest().getURI().getPath();

		// ==========================
		// Public APIs
		// ==========================
		if (path.startsWith("/api/v1/auth")) {
			return chain.filter(exchange);
		}

		String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {

			return unauthorized(exchange, "Authorization header is missing.");
		}

		String token = authHeader.substring(7);

		if (!jwtService.validateToken(token)) {

			return unauthorized(exchange, "Invalid or expired JWT token.");
		}

		Long userId = jwtService.extractUserId(token);

		String email = jwtService.extractUsername(token);

		String role = jwtService.extractRole(token);

		ServerHttpRequest mutatedRequest = exchange.getRequest().mutate().header("X-User-Id", String.valueOf(userId))
				.header("X-User-Email", email).header("X-User-Role", role).build();

		return chain.filter(exchange.mutate().request(mutatedRequest).build());
	}

	private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {

		exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);

		exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

		APIResponse<Object> response = APIResponse.failure(HttpStatus.UNAUTHORIZED.value(), message);

		try {

			String json = objectMapper.writeValueAsString(response);

			DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(json.getBytes(StandardCharsets.UTF_8));

			return exchange.getResponse().writeWith(Mono.just(buffer));

		} catch (Exception e) {

			return exchange.getResponse().setComplete();
		}
	}

	@Override
	public int getOrder() {
		return -1;
	}
}