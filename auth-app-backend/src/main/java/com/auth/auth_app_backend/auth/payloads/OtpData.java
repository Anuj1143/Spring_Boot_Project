package com.auth.auth_app_backend.auth.payloads;

import java.time.Instant;

public record OtpData(
        String identifier,
        String otpHash,
        Instant expiresAt,
        int attempts
) {
    public boolean isExpired(){
        return Instant.now().isAfter(expiresAt);
    }
}
