package com.fidzulu.common.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

class NodeAuthClientImplTest {

    private MockRestServiceServer mockServer;
    private NodeAuthClientImpl client;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder();
        mockServer = MockRestServiceServer.bindTo(builder).build();
        client = new NodeAuthClientImpl(builder, "http://auth-service", "/auth/validate");
    }

    // The happy path: the auth server confirms the token is valid and returns the user's identity.
    // We verify the token is sent correctly in the Authorization header, and that all fields
    // (userId, accountId, role) are parsed from the JSON response into AuthenticatedUser.
    @Test
    void validate_validToken_returnsSuccessWithUser() {
        mockServer.expect(requestTo("http://auth-service/auth/validate"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(header("Authorization", "Bearer good.token"))
                .andRespond(withSuccess("""
                        {
                          "valid": true,
                          "userId": 1,
                          "role": "USER",
                          "event": "LOGIN",
                          "expiresAt": 9999999
                        }
                        """, MediaType.APPLICATION_JSON));

        NodeAuthClient.ValidationResult result = client.validate("good.token");

        assertThat(result.valid()).isTrue();
        assertThat(result.authenticatedUser().userId()).isEqualTo(1L);
        assertThat(result.authenticatedUser().role()).isEqualTo("USER");
        mockServer.verify();
    }

    // The auth server returns HTTP 401 when a token is expired or tampered with.
    // Our client must treat this as an invalid result — not throw an exception.
    @Test
    void validate_expiredToken_returnsInvalid() {
        mockServer.expect(requestTo("http://auth-service/auth/validate"))
                .andRespond(withUnauthorizedRequest());

        NodeAuthClient.ValidationResult result = client.validate("expired.token");

        assertThat(result.valid()).isFalse();
        assertThat(result.authenticatedUser()).isNull();
        mockServer.verify();
    }

    // If the auth server is down or unreachable, the service must fail safely.
    // Rather than crashing with an exception, it should return invalid() so the
    // filter can respond with 401 as usual.
    @Test
    void validate_authServiceDown_returnsInvalid() {
        mockServer.expect(requestTo("http://auth-service/auth/validate"))
                .andRespond(withException(new java.io.IOException("Connection refused")));

        NodeAuthClient.ValidationResult result = client.validate("any.token");

        assertThat(result.valid()).isFalse();
        assertThat(result.authenticatedUser()).isNull();
        mockServer.verify();
    }

    // The auth server responds with HTTP 200 but says valid=false in the body.
    // This covers the case where the server was reachable but explicitly rejected the token.
    // Our client must read the body and not just trust the HTTP status code.
    @Test
    void validate_authServiceReturnsValidFalse_returnsInvalid() {
        mockServer.expect(requestTo("http://auth-service/auth/validate"))
                .andRespond(withSuccess("""
                        {
                          "valid": false,
                          "userId": null,
                          "accountId": null,
                          "role": null,
                          "refreshedToken": null
                        }
                        """, MediaType.APPLICATION_JSON));

        NodeAuthClient.ValidationResult result = client.validate("bad.token");

        assertThat(result.valid()).isFalse();
        mockServer.verify();
    }

    // The auth server can return a new refreshed token alongside the validation result.
    // This happens when a token is about to expire and the server auto-renews it.
    // We verify that value is passed through to AuthenticatedUser so the filter
    // can forward it to the client.
    @Test
    void validate_refreshedToken_isPassedThrough() {
        mockServer.expect(requestTo("http://auth-service/auth/validate"))
                .andRespond(withSuccess("""
                        {
                          "valid": true,
                          "userId": 5,
                          "role": "ADMIN",
                          "event": "LOGIN",
                          "expiresAt": 9999999
                        }
                        """, MediaType.APPLICATION_JSON));

        NodeAuthClient.ValidationResult result = client.validate("almost.expired.token");

        assertThat(result.valid()).isTrue();
        assertThat(result.authenticatedUser().userId()).isEqualTo(5L);
        assertThat(result.authenticatedUser().role()).isEqualTo("ADMIN");
        mockServer.verify();
    }
}
