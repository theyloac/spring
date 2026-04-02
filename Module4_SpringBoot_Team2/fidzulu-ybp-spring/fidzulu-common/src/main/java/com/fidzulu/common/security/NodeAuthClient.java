package com.fidzulu.common.security;

/**
 * Contract for calling the Node.js auth service to validate a JWT.
 */
public interface NodeAuthClient {

    /**
     * Sends the token to the Node.js auth service for validation.
     *
     * @param token the raw JWT string (without "Bearer " prefix)
     * @return a ValidationResult indicating success/failure and user identity
     */
    ValidationResult validate(String token);

    /**
     * Result of a token validation call.
     *
     * @param valid             true if the token is valid and not expired
     * @param authenticatedUser the user identity returned by the auth server (null if invalid)
     */
    record ValidationResult(boolean valid, AuthenticatedUser authenticatedUser) {

        public static ValidationResult invalid() {
            return new ValidationResult(false, null);
        }

        public static ValidationResult success(AuthenticatedUser user) {
            return new ValidationResult(true, user);
        }
    }
}
