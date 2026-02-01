package com.auth.auth_app_backend.exceptions;

import com.auth.auth_app_backend.auth.payloads.AuthErrorCode;

public class InvalidOtpException extends AuthException{
    public InvalidOtpException() {
        super(AuthErrorCode.OTP_INVALID, "Invalid OTP");
    }
}
