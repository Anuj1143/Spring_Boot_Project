package com.auth.auth_app_backend.auth.mapper;

import com.auth.auth_app_backend.auth.entities.OtpEntity;
import com.auth.auth_app_backend.auth.payloads.OtpData;

public class OtpMapper {

    public static OtpData  toDomain(OtpEntity e){
            return new OtpData(
                    e.getIdentifier(),
                    e.getOtpHash(),
                    e.getExpiresAt(),
                    e.getAttempts()
            );

    }
    public static OtpEntity toEntity(OtpData data){
        return OtpEntity.builder()
                .identifier(data.identifier())
                .otpHash(data.otpHash())
                .attempts(data.attempts())
                .expiresAt(data.expiresAt())
                .build();
    }
}
