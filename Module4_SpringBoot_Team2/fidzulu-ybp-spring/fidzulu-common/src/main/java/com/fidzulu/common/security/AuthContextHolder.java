package com.fidzulu.common.security;

/**
 * Holds the authenticated user for the duration of a single HTTP request.
 *
 * Uses a ThreadLocal so each request thread has its own isolated copy —
 * no risk of one request seeing another request's user data.
 *
 * Lifecycle (managed by JwtAuthenticationFilter):
 *   1. set()   — called after successful token validation
 *   2. get()   — called by controllers/services to read the current user
 *   3. clear() — called in the filter's finally block to prevent memory leaks
 */
public class AuthContextHolder {

    private final ThreadLocal<AuthenticatedUser> context = new ThreadLocal<>();

    public void set(AuthenticatedUser user) {
        context.set(user);
    }

    public AuthenticatedUser get() {
        return context.get();
    }

    public void clear() {
        context.remove();
    }
}
