package com.auth.auth_app_backend.auth.services;

import com.auth.auth_app_backend.auth.payloads.TokenPair;

public interface OtpAuthService {
    TokenPair loginWithOtp(String email, String otp);
}
