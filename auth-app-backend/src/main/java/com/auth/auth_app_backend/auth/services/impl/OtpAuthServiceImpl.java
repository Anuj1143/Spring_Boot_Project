package com.auth.auth_app_backend.auth.services.impl;

import com.auth.auth_app_backend.auth.services.OtpAuthService;
import com.auth.auth_app_backend.auth.services.OtpVerificationService;
import com.auth.auth_app_backend.auth.payloads.TokenPair;
import com.auth.auth_app_backend.auth.services.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OtpAuthServiceImpl implements OtpAuthService{

    private final OtpVerificationService otpVerificationService;
    private final TokenService tokenService;
    @Override
    public TokenPair loginWithOtp(String email, String otp) {
        otpVerificationService.verify(email, otp);
        return tokenService.issueTokenByEmail(email);
    }
}

