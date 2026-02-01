package com.auth.auth_app_backend.auth.services.impl;

import com.auth.auth_app_backend.auth.payloads.OtpData;
import com.auth.auth_app_backend.auth.payloads.OtpPolicy;
import com.auth.auth_app_backend.auth.services.OtpStore;
import com.auth.auth_app_backend.auth.services.OtpVerificationService;
import com.auth.auth_app_backend.exceptions.InvalidOtpException;
import com.auth.auth_app_backend.exceptions.OtpAttemptsExceededException;
import com.auth.auth_app_backend.exceptions.OtpExpiredException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultOtpVerificationService implements OtpVerificationService {

    private final OtpStore otpStore;
    private final PasswordEncoder passwordEncoder;
    private final OtpPolicy otpPolicy;

    @Override
    public void verify(String identifier, String otp) {

        OtpData data=otpStore.find(identifier).orElseThrow(InvalidOtpException::new);
        if(data.isExpired()){
            otpStore.delete(identifier);
            throw new OtpExpiredException();
        }
        if(!passwordEncoder.matches(otp, data.otpHash())){
            handleInvalidAttempt(data);
        }
        if (!passwordEncoder.matches(otp.trim(), data.otpHash())) {
            handleInvalidAttempt(data);
        }
        otpStore.delete(identifier);
    }
    private void handleInvalidAttempt(OtpData data){
            int attempts=data.attempts()+1;
            if(attempts>=otpPolicy.maxAttempts()){
                otpStore.delete(data.identifier());
                throw new OtpAttemptsExceededException();
            }
            otpStore.save(
                    new OtpData(
                            data.identifier(),
                            data.otpHash(),
                            data.expiresAt(),
                            attempts
                    )
            );
            throw new InvalidOtpException();
    }
}
