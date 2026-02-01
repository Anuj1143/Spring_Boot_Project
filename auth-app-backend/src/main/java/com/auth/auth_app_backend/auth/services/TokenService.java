package com.auth.auth_app_backend.auth.services;

import com.auth.auth_app_backend.auth.entities.User;
import com.auth.auth_app_backend.auth.payloads.TokenPair;

public interface TokenService {

    TokenPair issueTokens(User user);
    TokenPair issueTokenByEmail(String email);
}
