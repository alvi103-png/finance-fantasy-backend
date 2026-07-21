package com.financefantasy.backend.dto.response;

public record AuthResponse(
        String token,
        String name,
        String email
) {
}
