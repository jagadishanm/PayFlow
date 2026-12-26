package com.payflow.user.dto;

public record RegisterResponse(
        Long userId,
        String name,
        String email,
        String accountStatus,
        String message
) {
}