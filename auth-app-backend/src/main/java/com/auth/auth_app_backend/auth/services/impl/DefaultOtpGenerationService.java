package com.auth.auth_app_backend.auth.services.impl;

import com.auth.auth_app_backend.auth.payloads.OtpData;
import com.auth.auth_app_backend.auth.payloads.OtpPolicy;
import com.auth.auth_app_backend.auth.services.OtpGenerationService;
import com.auth.auth_app_backend.auth.services.OtpStore;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class DefaultOtpGenerationService implements OtpGenerationService {
    private final OtpStore otpStore;
    private final PasswordEncoder passwordEncoder;
    private  final OtpPolicy otpPolicy;
    @Override
    public void generate(String identifier) {
        // remove any previous OTP
        otpStore.delete(identifier);
        String otp=String.valueOf(ThreadLocalRandom.current().nextInt(100000,999999));
        OtpData data=new OtpData(
                identifier,
                passwordEncoder.encode(otp),
                Instant.now().plus(otpPolicy.expiry()),
                0
        );

        otpStore.save(data);
        System.out.println("OTP FOR"+identifier + " = " + otp);

    }
}
