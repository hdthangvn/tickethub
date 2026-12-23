package com.tickethub.tickethub.user.web;

public record LoginResponse(String accessToken, String tokenType, long expiresIn) {
}