package com.auth.auth_app_backend.auth.config;

import com.auth.auth_app_backend.auth.mapper.OtpMapper;
import com.auth.auth_app_backend.auth.payloads.OtpData;
import com.auth.auth_app_backend.auth.repositories.OtpRepository;
import com.auth.auth_app_backend.auth.services.OtpStore;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class JpaOtpStore  implements OtpStore {

    private final OtpRepository otpRepository;


    @Override
    public Optional<OtpData> find(String identifier) {
        return otpRepository.findById(identifier).map(OtpMapper::toDomain);
    }

    @Override
    public void save(OtpData data) {
        otpRepository.save(OtpMapper.toEntity(data));

    }

    @Override
    public void delete(String identifier) {
        otpRepository.deleteById(identifier);
    }
}
