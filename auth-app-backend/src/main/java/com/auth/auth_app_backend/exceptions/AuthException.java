package com.auth.auth_app_backend.exceptions;

import com.auth.auth_app_backend.auth.payloads.AuthErrorCode;
import lombok.Getter;

@Getter
public abstract class AuthException extends RuntimeException{
    private final AuthErrorCode errorCode;

    protected AuthException(AuthErrorCode errorCode, String message){
        super(message);
        this.errorCode=errorCode;
    }


}
