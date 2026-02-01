package com.auth.auth_app_backend.auth.controllers;

import com.auth.auth_app_backend.auth.payloads.*;
import com.auth.auth_app_backend.auth.entities.RefreshToken;
import com.auth.auth_app_backend.auth.entities.User;
import com.auth.auth_app_backend.auth.repositories.RefreshTokenRepository;
import com.auth.auth_app_backend.auth.repositories.UserRepository;
import com.auth.auth_app_backend.auth.services.OtpAuthService;
import com.auth.auth_app_backend.auth.services.impl.CookieService;
import com.auth.auth_app_backend.auth.services.impl.DefaultOtpGenerationService;
import com.auth.auth_app_backend.auth.services.impl.JwtService;
import com.auth.auth_app_backend.auth.services.AuthService;
import com.auth.auth_app_backend.auth.services.impl.OtpAuthServiceImpl;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final ModelMapper mapper;
    private final RefreshTokenRepository refreshTokenRepository;
    private final CookieService cookieService;
    private final OtpAuthService otpAuthService;
    private final DefaultOtpGenerationService otpGenerationService;
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest loginRequest, HttpServletResponse response){
        //authenticate
        Authentication authenticate = authenticate(loginRequest);
        User user= userRepository.findByEmail(loginRequest.email()).orElseThrow(()->new BadCredentialsException("Invalid Username or Password"));
        if(!user.isEnable()){
            throw  new DisabledException("User is disabled");
        }
        String jti= UUID.randomUUID().toString();
        var refreshTokenOb= RefreshToken.builder()
                .jti(jti)
                .user(user)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(jwtService.getRefreshTtlSeconds()))
                .revoked(false)
                .build();
        //save information about refresh token
        refreshTokenRepository.save(refreshTokenOb);
        //access-generate token
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken=jwtService.generateRefreshToken(user, refreshTokenOb.getJti());
        //use cookie service to attach refresh token in cookie
        cookieService.attachRefreshToken(response,refreshToken, (int)jwtService.getRefreshTtlSeconds());
        cookieService.addNoStoreHeader(response);

        TokenResponse tokenResponse = TokenResponse.of(accessToken, refreshToken, jwtService.getAccessTtlSeconds(), mapper.map(user, UserDto.class));
        return ResponseEntity.ok(tokenResponse);
    }

    private Authentication authenticate(LoginRequest loginRequest) {
        try{
               return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));

        }catch (Exception e){
            throw new BadCredentialsException("Invalid username or password");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto){
         return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(userDto));
    }


    //access and refresh  token renew  api
    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refreshToken(@RequestBody(required = false) RefreshTokenRequest body, HttpServletResponse response, HttpServletRequest request){
        String refreshToken=readRefreshTokenFromRequest(body, request).orElseThrow(()->new BadCredentialsException("Refresh token is missing"));
        if(!jwtService.isRefrshToken(refreshToken)){
            throw new BadCredentialsException("Invalid Refresh Token type");
        }
        String jti=jwtService.getJti(refreshToken);
        UUID userId=jwtService.getUserId(refreshToken);
        RefreshToken storedRefreshToken = refreshTokenRepository.findByJti(jti).orElseThrow(() -> new BadCredentialsException("Refresh Token not recognized"));
        if(storedRefreshToken.isRevoked()){
            throw new BadCredentialsException("Refresh Token expired or revoked");
        }
        if(storedRefreshToken.getExpiresAt().isBefore(Instant.now())){
            throw new BadCredentialsException("Refresh Token Expired");
        }
        if(!storedRefreshToken.getUser().getId().equals(userId)){
            throw new BadCredentialsException("Refresh token does not belong to this user");
        }
        //rotate the refresh token
        storedRefreshToken.setRevoked(true);
        String newJti= UUID.randomUUID().toString();
        storedRefreshToken.setReplacedByToken(newJti);
        refreshTokenRepository.save(storedRefreshToken);

        User user = storedRefreshToken.getUser();
        var newRefreshTokenOb=RefreshToken.builder()
                .jti(newJti)
                .user(user)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(jwtService.getRefreshTtlSeconds()))
                .revoked(false)
                .build();
        refreshTokenRepository.save(newRefreshTokenOb);
        String newAccessToken=jwtService.generateAccessToken(user);
        String newRefreshToken=jwtService.generateRefreshToken(user,newRefreshTokenOb.getJti());

        cookieService.attachRefreshToken(response,newRefreshToken, (int)jwtService.getRefreshTtlSeconds());
        cookieService.addNoStoreHeader(response);
        return ResponseEntity.ok(TokenResponse.of(newAccessToken,newRefreshToken, jwtService.getAccessTtlSeconds(), mapper.map(user, UserDto.class)));


    }
    // this method will read refresh token from request header or body
    private Optional<String> readRefreshTokenFromRequest(RefreshTokenRequest body, HttpServletRequest request) {
        //1. prefer reading refresh token from cookie
        if(request.getCookies()!=null){
         Optional<String> fromCookie=Arrays.stream(request.getCookies())
                    .filter(c ->cookieService.getRefreshTokenCookieName().equals(c.getName()))
                    .map(Cookie::getValue)
                    .filter(v->!v.isBlank())
                    .findFirst();

         if(fromCookie.isPresent()){
             return fromCookie;
         }
        }

        //2. Body:
        if(body!=null && body.refreshToken()!=null && !body.refreshToken().isBlank()){
            return Optional.of(body.refreshToken());
        }
          //3.custom header
        String refreshHeader =request.getHeader("X-Refresh-Token");
        if(refreshHeader!=null && !refreshHeader.isBlank()){
            return Optional.of(refreshHeader.trim());
        }

        //authorization= bearer<refresh token>
        String authHeader= request.getHeader(HttpHeaders.AUTHORIZATION);
        if(authHeader!=null && authHeader.regionMatches(true, 0,  "Bearer ",0, 7 )){
            String candidate=authHeader.substring(7).trim();
            if(!candidate.isEmpty()){
                try{
                    if(jwtService.isRefrshToken(candidate)){
                        return Optional.of(candidate);
                    }
                }catch (Exception ignored){

                }
            }
        }
        return Optional.empty();

    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request, HttpServletResponse response){
    readRefreshTokenFromRequest(null, request).ifPresent(token->{
        try{
            if(jwtService.isRefrshToken(token)){
                String jti=jwtService.getJti(token);
                refreshTokenRepository.findByJti(jti).ifPresent(refreshToken -> {
                    refreshToken.setRevoked(true);
                    refreshTokenRepository.save(refreshToken);
                });

            }

        }catch (JwtException ignored){

        }
    });
    //use Cookie Util(same Behaviour
        cookieService.clearRefreshCookie(response);
        cookieService.addNoStoreHeader(response);
        SecurityContextHolder.clearContext();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/otp/generate")
    public ResponseEntity<Void> generateOtp(@RequestParam String email){
        otpGenerationService.generate(email);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/otp/verify")
    public ResponseEntity<TokenPair> loginWithOtp(@Valid @RequestBody OtpLoginRequest request){
        TokenPair tokens= otpAuthService.loginWithOtp(request.email(), request.otp());
        return ResponseEntity.ok(tokens);
    }
}
