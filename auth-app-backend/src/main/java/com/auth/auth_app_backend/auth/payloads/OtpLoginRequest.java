package com.auth.auth_app_backend.auth.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record OtpLoginRequest(
        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Otp is required")
         @Pattern(regexp = "\\d{6}" ,message = "OTP must be 6 digit")
        String otp
) {
}
