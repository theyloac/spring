package com.fidzulu.common.security;

/**
 * Holds the identity of the authenticated user extracted from
 * the Node.js token validation response.
 * Stored in request scope after a successful JWT validation.
 */
public record AuthenticatedUser(
        Long userId,
        Long accountId,
        String role,
        String refreshedToken
) {}
