package com.techpixe.auth.dto;

import com.techpixe.auth.enums.Role;

public record LoginResponseDto(

        String token,
        Long id,
        String fullName,
        String email,
        Role role

) {}