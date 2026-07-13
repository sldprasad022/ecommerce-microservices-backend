package com.techpixe.auth.mapper;

import org.mapstruct.Mapper;

import com.techpixe.auth.dto.LoginResponseDto;
import com.techpixe.auth.dto.RegisterRequestDto;
import com.techpixe.auth.dto.RegisterResponseDto;
import com.techpixe.auth.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(RegisterRequestDto request);

    RegisterResponseDto toRegisterResponseDto(User user);

    LoginResponseDto toLoginResponseDto(User user);

}
