package com.auth.auth_app_backend.auth.payloads;

public record TokenPair(String  accessToken, String refreshToken) {
}
