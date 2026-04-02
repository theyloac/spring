package com.fidzulu.common.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Configures Swagger UI for all FidZulu microservices.
 *
 * Defines the Bearer token security scheme so the Authorize padlock
 * appears in Swagger UI. Once a token is entered there, it is sent
 * automatically on every request — allowing teammates to test
 * JWT-protected endpoints without using curl.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title       = "FidZulu API",
                version     = "1.0",
                description = "FidZulu YBP Microservice — requires a valid JWT Bearer token"
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name   = "bearerAuth",
        type   = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description  = "Paste your JWT token from POST /api/v1/auth/login on the Node auth server"
)
public class OpenApiConfig {
}
