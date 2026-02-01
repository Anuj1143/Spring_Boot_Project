package com.auth.auth_app_backend.auth.repositories;

import com.auth.auth_app_backend.auth.entities.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpRepository extends JpaRepository<OtpEntity,String> {

}
