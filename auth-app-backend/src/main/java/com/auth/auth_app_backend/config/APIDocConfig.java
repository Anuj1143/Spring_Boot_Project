package com.auth.auth_app_backend.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Auth Application Build by Anuj",
                description = "Generic auth app that can be used with any Application",
                contact = @Contact(
                        name = "Anuj Mourya",
                        url = "http://localost:8081",
                        email = "aanujmaurya8127@gmail.com"

                ),
                version = "1.0",
                summary = "This app is very useful for authentication "

        ),
        security ={
                @SecurityRequirement(
                        name = "bearerAuth"
                )
        }
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",  //authorization: Bearer then token
        bearerFormat = "JWT"
)
public class APIDocConfig {

}
