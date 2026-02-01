package com.auth.auth_app_backend.auth.config;

import com.auth.auth_app_backend.auth.payloads.OtpPolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class OtpConfiguration {
    @Bean
    public OtpPolicy otpPolicy(){
        return new OtpPolicy(5, Duration.ofMinutes(5));
    }
}
