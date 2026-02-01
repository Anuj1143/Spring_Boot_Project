package com.auth.auth_app_backend.exceptions;

import com.auth.auth_app_backend.auth.payloads.AuthErrorCode;

public class OtpNotFoundException extends AuthException{
    public OtpNotFoundException() {
        super(AuthErrorCode.OTP_NOT_FOUND, "OTP Not Found");
    }
}
