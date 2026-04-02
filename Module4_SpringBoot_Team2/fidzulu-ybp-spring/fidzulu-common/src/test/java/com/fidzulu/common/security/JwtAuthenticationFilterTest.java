package com.fidzulu.common.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    @Mock
    private NodeAuthClient nodeAuthClient;

    @Mock
    private FilterChain filterChain;

    private AuthContextHolder authContextHolder;
    private JwtAuthenticationFilter filter;

    @BeforeEach
    void setUp() {
        authContextHolder = new AuthContextHolder();
        filter = new JwtAuthenticationFilter(nodeAuthClient, authContextHolder);
    }

    // A request with no Authorization header at all should be immediately rejected.
    // The auth client should never even be called — there is nothing to validate.
    @Test
    void missingAuthorizationHeader_returns401() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilterInternal(request, response, filterChain);

        assertThat(response.getStatus()).isEqualTo(401);
        verifyNoInteractions(nodeAuthClient, filterChain);
    }

    // A request using Basic auth (username/password) instead of a Bearer token
    // should be rejected. The filter only understands "Bearer <token>" format.
    @Test
    void headerWithoutBearerPrefix_returns401() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Basic dXNlcjpwYXNz");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilterInternal(request, response, filterChain);

        assertThat(response.getStatus()).isEqualTo(401);
        verifyNoInteractions(nodeAuthClient, filterChain);
    }

    // A request with a token that the auth server says is invalid (e.g. expired)
    // should be rejected. The controller must never execute.
    @Test
    void invalidToken_returns401() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer expired.token.here");
        MockHttpServletResponse response = new MockHttpServletResponse();

        when(nodeAuthClient.validate("expired.token.here"))
                .thenReturn(NodeAuthClient.ValidationResult.invalid());

        filter.doFilterInternal(request, response, filterChain);

        assertThat(response.getStatus()).isEqualTo(401);
        verify(filterChain, never()).doFilter(request, response);
    }

    // A request with a valid token should pass through to the controller.
    // The filter chain's doFilter() must be called — that's what continues the request.
    @Test
    void validToken_continuesFilterChain() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid.token.here");
        MockHttpServletResponse response = new MockHttpServletResponse();

        AuthenticatedUser user = new AuthenticatedUser(42L, 7L, "USER", null);
        when(nodeAuthClient.validate("valid.token.here"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        filter.doFilterInternal(request, response, filterChain);

        assertThat(response.getStatus()).isEqualTo(200);
        verify(filterChain).doFilter(request, response);
    }

    // After validation, the user identity must be available in the AuthContextHolder
    // so that controllers can call authContextHolder.get() to know who made the request.
    // We capture the value mid-request (inside the filter chain mock) to check it's there.
    @Test
    void validToken_setsAuthenticatedUserInContext() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid.token.here");
        MockHttpServletResponse response = new MockHttpServletResponse();

        AuthenticatedUser user = new AuthenticatedUser(42L, 7L, "ADMIN", "new.token");
        when(nodeAuthClient.validate("valid.token.here"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        // Capture the context value during filter chain execution
        AtomicAuthenticatedUser captured = new AtomicAuthenticatedUser();
        doAnswer(inv -> {
            captured.value = authContextHolder.get();
            return null;
        }).when(filterChain).doFilter(request, response);

        filter.doFilterInternal(request, response, filterChain);

        assertThat(captured.value).isEqualTo(user);
    }

    // After the request finishes, the filter must remove the user from the holder.
    // This tests the finally block — if clear() wasn't called, the next request on
    // the same thread would inherit the previous user's identity.
    @Test
    void afterRequest_contextIsCleared() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer valid.token.here");
        MockHttpServletResponse response = new MockHttpServletResponse();

        AuthenticatedUser user = new AuthenticatedUser(42L, 7L, "USER", null);
        when(nodeAuthClient.validate("valid.token.here"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        filter.doFilterInternal(request, response, filterChain);

        assertThat(authContextHolder.get()).isNull();
    }

    // Security headers must appear on every response — including rejected ones.
    // A request with no token still gets X-Content-Type-Options, X-Frame-Options, etc.
    @Test
    void everyResponse_hasSecurityHeaders() throws ServletException, IOException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilterInternal(request, response, filterChain);

        assertThat(response.getHeader("X-Content-Type-Options")).isEqualTo("nosniff");
        assertThat(response.getHeader("X-Frame-Options")).isEqualTo("deny");
        assertThat(response.getContentType()).contains("application/json");
    }

    // Simple helper to capture a value inside a lambda
    private static class AtomicAuthenticatedUser {
        AuthenticatedUser value;
    }
}
