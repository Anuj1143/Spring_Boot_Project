package com.auth.auth_app_backend.auth.payloads;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

public record OtpPolicy(int maxAttempts, Duration expiry) {
}
