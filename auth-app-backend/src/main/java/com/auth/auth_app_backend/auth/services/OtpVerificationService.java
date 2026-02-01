package com.auth.auth_app_backend.auth.services;

public interface OtpVerificationService {

    void verify(String identifier, String otp);
}
