package com.techpixe.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.auth.dto.LoginRequestDto;
import com.techpixe.auth.dto.LoginResponseDto;
import com.techpixe.auth.dto.RegisterRequestDto;
import com.techpixe.auth.dto.RegisterResponseDto;
import com.techpixe.auth.service.AuthService;
import com.techpixe.auth.utils.APIResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<APIResponse<RegisterResponseDto>> register(
			@Valid @RequestBody RegisterRequestDto registerRequestDto) {
		RegisterResponseDto response = authService.register(registerRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(APIResponse.success(HttpStatus.CREATED.value(), "User registered successfully", response));
	}

	@PostMapping("/login")
	public ResponseEntity<APIResponse<LoginResponseDto>> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
		LoginResponseDto response = authService.login(loginRequestDto);
		return ResponseEntity.ok(APIResponse.success(HttpStatus.OK.value(), "Login successful", response));
	}

	@GetMapping("/user")
	@PreAuthorize("hasRole('USER')")
	public String user() {
		return "USER API";
	}

	@GetMapping("/admin")
	@PreAuthorize("hasRole('ADMIN')")
	public String admin() {
		return "ADMIN API";
	}

	@GetMapping("/super-admin")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	public String superAdmin() {
		return "SUPER ADMIN API";
	}

}
