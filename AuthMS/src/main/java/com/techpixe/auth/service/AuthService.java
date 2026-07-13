package com.techpixe.auth.service;

import com.techpixe.auth.dto.LoginRequestDto;
import com.techpixe.auth.dto.LoginResponseDto;
import com.techpixe.auth.dto.RegisterRequestDto;
import com.techpixe.auth.dto.RegisterResponseDto;

public interface AuthService {

    RegisterResponseDto register(RegisterRequestDto registerRequestDto);
    
    LoginResponseDto login(LoginRequestDto loginRequestDto);

}
