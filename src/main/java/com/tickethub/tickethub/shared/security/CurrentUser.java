package com.tickethub.tickethub.shared.security;

import org.springframework.security.oauth2.jwt.Jwt;

public record CurrentUser(Long id, String role) {

    public static CurrentUser from(Jwt jwt) {
        return new CurrentUser(Long.valueOf(jwt.getSubject()), jwt.getClaimAsString("role"));
    }

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}