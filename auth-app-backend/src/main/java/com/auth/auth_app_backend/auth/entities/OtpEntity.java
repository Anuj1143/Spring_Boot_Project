package com.auth.auth_app_backend.auth.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;
@Entity
@Table(name = "otp_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpEntity {
    @Id
    private String identifier;
    private String otpHash;
    private Instant expiresAt;
    private int attempts;
}
