package com.fidzulu.common.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Intercepts every incoming HTTP request and validates the JWT token
 * before any controller logic executes.
 *
 * Also applies OWASP-recommended security headers to every response,
 * regardless of whether the request is accepted or rejected.
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    private final NodeAuthClient nodeAuthClient;
    private final AuthContextHolder authContextHolder;

    /**
     * Exclude Swagger/OpenAPI endpoints from JWT authentication
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.startsWith("/swagger-ui") || 
               path.startsWith("/v1/api-docs") ||               path.startsWith("/api-docs") ||               path.equals("/swagger-ui.html");
    }

    public JwtAuthenticationFilter(NodeAuthClient nodeAuthClient, AuthContextHolder authContextHolder) {
        this.nodeAuthClient = nodeAuthClient;
        this.authContextHolder = authContextHolder;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        applySecurityHeaders(response);

        String authHeader = request.getHeader(AUTHORIZATION_HEADER);

        // No token present — reject immediately with 401
        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            log.warn("Request to {} rejected: missing or malformed Authorization header", request.getRequestURI());
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
            return;
        }

        String token = authHeader.substring(BEARER_PREFIX.length());

        // Call Node.js auth service to validate the token
        NodeAuthClient.ValidationResult result = nodeAuthClient.validate(token);

        if (!result.valid()) {
            log.warn("Request to {} rejected: token validation failed", request.getRequestURI());
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
            return;
        }

        // Store the authenticated user in request-scoped context for downstream use
        authContextHolder.set(result.authenticatedUser());

        try {
            filterChain.doFilter(request, response);
        } finally {
            // Always clean up the context after the request completes
            authContextHolder.clear();
        }
    }

    private void applySecurityHeaders(HttpServletResponse response) {
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-Frame-Options", "deny");
        response.setContentType("application/json");
    }
}
