package com.auth.auth_app_backend.auth.payloads;

public enum AuthErrorCode {

    OTP_INVALID,
    OTP_EXPIRED,
    OTP_ATTEMPTS_EXCEEDED,
    OTP_NOT_FOUND,

    BAD_CREDENTIALS,
    USER_DISABLED,
    USER_NOT_FOUND,

    TOKEN_EXPIRED,
    TOKEN_INVALID
}
