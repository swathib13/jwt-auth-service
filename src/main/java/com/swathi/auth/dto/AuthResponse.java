package com.swathi.auth.dto;

public record AuthResponse(
    String accessToken,
    String refreshToken,
    String tokenType,
    String username
) {
    public AuthResponse(String accessToken, String refreshToken, String username) {
        this(accessToken, refreshToken, "Bearer", username);
    }
}
