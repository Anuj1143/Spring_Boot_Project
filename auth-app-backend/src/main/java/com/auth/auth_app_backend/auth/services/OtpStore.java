package com.auth.auth_app_backend.auth.services;

import com.auth.auth_app_backend.auth.payloads.OtpData;

import java.util.Optional;

public interface OtpStore {
    Optional<OtpData> find(String identifier);
    void save(OtpData data);
    void delete(String identifier);
}
