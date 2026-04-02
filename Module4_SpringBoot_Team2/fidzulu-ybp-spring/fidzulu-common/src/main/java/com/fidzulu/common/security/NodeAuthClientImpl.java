package com.fidzulu.common.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

/**
 * Calls the Node.js auth service to validate incoming JWT tokens.
 * Never logs the token itself — only logs outcomes.
 *
 * Instantiated by SecurityAutoConfiguration — not a @Component.
 *
 * Node.js /api/v1/auth/verify contract:
 *   - Authorization: Bearer <token>  header  (required by Node's AuthGuard)
 *   - Body: { "token": "<token>" }           (required by the verify endpoint itself)
 *   - Response: { valid, userId, role, event, expiresAt }
 */
public class NodeAuthClientImpl implements NodeAuthClient {

    private static final Logger log = LoggerFactory.getLogger(NodeAuthClientImpl.class);

    private final RestClient restClient;
    private final String validatePath;

    public NodeAuthClientImpl(
            RestClient.Builder restClientBuilder,
            String authServiceUrl,
            String validatePath) {

        this.restClient = restClientBuilder
                .baseUrl(authServiceUrl)
                .build();
        this.validatePath = validatePath;
    }

    @Override
    public ValidationResult validate(String token) {
        try {
            NodeValidationResponse response = restClient.post()
                    .uri(validatePath)
                    .header("Authorization", "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new TokenRequest(token))
                    .retrieve()
                    .body(NodeValidationResponse.class);

            if (response == null || !response.valid()) {
                log.warn("Auth service returned invalid token response");
                return ValidationResult.invalid();
            }

            log.info("Token validated successfully for userId={}", response.userId());

            AuthenticatedUser user = new AuthenticatedUser(
                    response.userId(),
                    null,           // accountId not returned by /verify — resolved separately if needed
                    response.role(),
                    null            // refreshedToken not returned by /verify
            );

            return ValidationResult.success(user);

        } catch (RestClientResponseException ex) {
            // Node.js returned 4xx/5xx (e.g. 401 for expired token)
            log.warn("Auth service rejected token: HTTP {} - Response: {}", 
                ex.getStatusCode(), ex.getResponseBodyAsString());
            return ValidationResult.invalid();

        } catch (ResourceAccessException ex) {
            // Network failure, timeout, Node.js is down
            log.error("Auth service unreachable: {}", ex.getMessage());
            return ValidationResult.invalid();
        }
    }

    /**
     * Request body sent to Node.js /api/v1/auth/verify.
     */
    private record TokenRequest(String token) {}

    /**
     * Maps the JSON response body from the Node.js auth service.
     * Fields: valid, userId, role, event, expiresAt
     */
    private record NodeValidationResponse(
            boolean valid,
            Long userId,
            String role,
            String event,
            Long expiresAt
    ) {}
}
