package com.auth.auth_app_backend.exceptions;

import com.auth.auth_app_backend.auth.payloads.AuthErrorCode;

public class OtpExpiredException extends AuthException{
    public OtpExpiredException() {
        super(AuthErrorCode.OTP_EXPIRED, "OTP Expired");
    }
}
