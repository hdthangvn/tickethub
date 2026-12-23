package com.tickethub.tickethub.user.web;

import com.tickethub.tickethub.user.domain.User;
import java.time.Instant;

public record UserResponse(Long id, String email, String fullName, String role, Instant createdAt) {

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getRole().name(),
                user.getCreatedAt());
    }
}