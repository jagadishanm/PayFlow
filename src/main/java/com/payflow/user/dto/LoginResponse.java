package com.payflow.user.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        Long expiresIn,
        Long userId,
        String name,
        String email
) {
}