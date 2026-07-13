package com.techpixe.order.security;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Component
@RequestScope
@RequiredArgsConstructor
public class UserContext {

    private final HttpServletRequest request;

    public Long getUserId() {

        String userId = request.getHeader("X-User-Id");

        if (userId == null || userId.isBlank()) {
            throw new RuntimeException("User Id header is missing.");
        }

        return Long.valueOf(userId);
    }

    public String getEmail() {

        String email = request.getHeader("X-User-Email");

        if (email == null || email.isBlank()) {
            throw new RuntimeException("User Email header is missing.");
        }

        return email;
    }

    public String getRole() {

        String role = request.getHeader("X-User-Role");

        if (role == null || role.isBlank()) {
            throw new RuntimeException("User Role header is missing.");
        }

        return role;
    }

    public boolean isAdmin() {

        return "ROLE_ADMIN".equals(getRole())
                || "ROLE_SUPER_ADMIN".equals(getRole());
    }

    public boolean isUser() {

        return "ROLE_USER".equals(getRole());
    }
}