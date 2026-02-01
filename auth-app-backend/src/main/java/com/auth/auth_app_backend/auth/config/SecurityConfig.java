package com.auth.auth_app_backend.auth.config;

import com.auth.auth_app_backend.dtos.ApiError;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final OAuth2SuccessHandler successHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
        .cors(Customizer.withDefaults())
                        .sessionManagement(sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                        .authorizeHttpRequests(authorizeHttpRequest->
                                    authorizeHttpRequest
                                            .requestMatchers(AppConstant.AUTH_PUBLIC_URLS).permitAll()
                                            .requestMatchers(AppConstant.AUTH_ADMIN_URLS).hasRole(AppConstant.ADMIN_ROLE)

                                            .requestMatchers(AppConstant.AUTH_GUEST_URLS).hasRole(AppConstant.GUEST_ROLE)
                                            .anyRequest().authenticated()
                )
                .oauth2Login(oauth2->
                            oauth2.successHandler(successHandler)
                                    .failureHandler(null)

                        ).logout(AbstractHttpConfigurer::disable)
                .exceptionHandling(ex->ex.authenticationEntryPoint((request, response, authException) -> {
                    //error message
                    //authException.printStackTrace();
                   response.setStatus(401);
                   response.setContentType("application/json");
                   String error=(String) request.getAttribute("error");
                    String message="Unauthorized Access!"+authException.getMessage();
                   if(error!=null){
                       message=error;
                   }

//                   Map<String, Object> errorMap=Map.of("message", message,  "statusCode",401);
                    var apiError= ApiError.of(HttpStatus.UNAUTHORIZED.value(), "Unauthorized Access! ", message,request.getRequestURI(),true);
                    var objectMapper=new ObjectMapper();
                   response.getWriter().write(objectMapper.writeValueAsString(apiError));




                })
                                .accessDeniedHandler((request, response, accessDeniedException) -> {
                                    response.setStatus(403);
                                    response.setContentType("application/json");
                                    String message= accessDeniedException.getMessage();
                                    String error=(String)request.getAttribute("error");
                                    if(error !=null){
                                        message=error;

                                    }
                                    var apiError=ApiError.of(HttpStatus.FORBIDDEN.value(), "Forbidden Access", message,request.getRequestURI(), true);
                                    var objectMapper=new ObjectMapper();
                                    response.getWriter().write(objectMapper.writeValueAsString(apiError));

                                })
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);



        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();

    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(@Value("${app.cors.front-end-url}") String corsUrls){
        String[] urls = corsUrls.trim().split(",");
        var config=new CorsConfiguration();
        config.setAllowedOrigins(Arrays.asList(urls));
        config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS","PATCH"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        var source=new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;

    }
}
