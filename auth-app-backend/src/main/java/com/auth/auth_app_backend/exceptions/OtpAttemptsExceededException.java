package com.auth.auth_app_backend.exceptions;

import com.auth.auth_app_backend.auth.payloads.AuthErrorCode;

public class OtpAttemptsExceededException extends AuthException{
    public OtpAttemptsExceededException() {
        super(AuthErrorCode.OTP_ATTEMPTS_EXCEEDED, "OTP attempts exceeded");
    }
}
