package com.auth.auth_app_backend.auth.services.impl;

import com.auth.auth_app_backend.auth.entities.User;
import com.auth.auth_app_backend.auth.payloads.TokenPair;
import com.auth.auth_app_backend.auth.repositories.UserRepository;
import com.auth.auth_app_backend.auth.services.TokenService;
import com.auth.auth_app_backend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {
    private final JwtService jwtService;
    private final UserRepository userRepository;


    @Override
    public TokenPair issueTokenByEmail(String email) {
        User user=userRepository.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("User Not Found"));
        return issueTokens(user);
    }
    @Override
    public TokenPair issueTokens(User user) {
        String jti= UUID.randomUUID().toString();
        String accessToken=jwtService.generateAccessToken(user);
        String refreshToken=jwtService.generateRefreshToken(user,jti);
        return new TokenPair(accessToken,refreshToken);
    }


}
