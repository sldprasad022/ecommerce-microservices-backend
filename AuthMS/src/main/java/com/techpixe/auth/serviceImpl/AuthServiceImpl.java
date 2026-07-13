package com.techpixe.auth.serviceImpl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.techpixe.auth.dto.LoginRequestDto;
import com.techpixe.auth.dto.LoginResponseDto;
import com.techpixe.auth.dto.RegisterRequestDto;
import com.techpixe.auth.dto.RegisterResponseDto;
import com.techpixe.auth.entity.User;
import com.techpixe.auth.enums.Role;
import com.techpixe.auth.exception.UserAlreadyExistsException;
import com.techpixe.auth.mapper.UserMapper;
import com.techpixe.auth.repository.UserRepository;
import com.techpixe.auth.security.JwtService;
import com.techpixe.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public RegisterResponseDto register(RegisterRequestDto registerRequestDto) {

        if (userRepository.existsByEmail(registerRequestDto.email())) {
            throw new UserAlreadyExistsException("Email already registered.");
        }

        User user = userMapper.toEntity(registerRequestDto);

        user.setPassword(passwordEncoder.encode(registerRequestDto.password()));
        user.setRole(Role.ROLE_USER);
        user.setActive(true);

        User savedUser = userRepository.save(user);

        return userMapper.toRegisterResponseDto(savedUser);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        authenticateUser(loginRequestDto);

        User user = getUserByEmail(loginRequestDto.email());

        String token = jwtService.generateToken(user);

        return new LoginResponseDto(
                token,
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole());
    }

    private void authenticateUser(LoginRequestDto loginRequestDto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.email(),loginRequestDto.password()));
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() ->new UsernameNotFoundException("User not found with email : " + email));
    }
}