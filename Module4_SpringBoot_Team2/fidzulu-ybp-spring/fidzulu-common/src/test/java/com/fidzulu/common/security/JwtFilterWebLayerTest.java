package com.fidzulu.common.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Web layer integration test for JWT security.
 *
 * Uses @WebMvcTest to load a real Spring MVC context — filter, interceptor, and a
 * minimal test controller all wired together — without starting a full server.
 *
 * @Import(SecurityAutoConfiguration.class) is required because @WebMvcTest loads only
 * a web layer slice and does not auto-apply library auto-configurations. Importing it
 * explicitly ensures the filter and interceptor beans are present in the test context.
 */
@WebMvcTest(controllers = PingController.class)
@Import(SecurityAutoConfiguration.class)
@TestPropertySource(properties = {
        "auth.service.url=http://localhost:3000",
        "auth.validate.path=/auth/validate"
})
class JwtFilterWebLayerTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockitoBean
    private NodeAuthClient nodeAuthClient;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        // Build MockMvc manually so the JwtAuthenticationFilter is applied.
        // @WebMvcTest's auto-configured MockMvc goes through DispatcherServlet only;
        // FilterRegistrationBean (used for embedded Tomcat) is not picked up.
        // Adding the filter here replicates the production filter chain in tests.
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .addFilters(jwtAuthenticationFilter)
                .build();
    }

    // --- Authentication (401) tests ---

    // A request with no Authorization header at all must be blocked.
    // This is the most basic security check — nothing gets through without a token.
    @Test
    void noToken_returns401() throws Exception {
        mockMvc.perform(get("/ping"))
                .andExpect(status().isUnauthorized());
    }

    // A request with a token that the auth server rejects must also be blocked.
    // The token is present but the auth server says it's invalid (expired, tampered, etc.).
    @Test
    void invalidToken_returns401() throws Exception {
        when(nodeAuthClient.validate("bad.token"))
                .thenReturn(NodeAuthClient.ValidationResult.invalid());

        mockMvc.perform(get("/ping")
                        .header("Authorization", "Bearer bad.token"))
                .andExpect(status().isUnauthorized());
    }

    // A request with a valid token must pass through to the controller and get a real response.
    // This confirms the full happy path: token → validation → controller → 200 OK.
    @Test
    void validToken_returns200() throws Exception {
        AuthenticatedUser user = new AuthenticatedUser(1L, 10L, "USER", null);
        when(nodeAuthClient.validate("good.token"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        mockMvc.perform(get("/ping")
                        .header("Authorization", "Bearer good.token"))
                .andExpect(status().isOk())
                .andExpect(content().string("pong"));
    }

    // --- Security headers tests ---

    // Even rejected requests (no token) must carry the OWASP security headers.
    // Headers must be present on every response, not just successful ones.
    @Test
    void everyResponse_hasSecurityHeaders() throws Exception {
        mockMvc.perform(get("/ping"))
                .andExpect(status().isUnauthorized())
                .andExpect(header().string("X-Content-Type-Options", "nosniff"))
                .andExpect(header().string("X-Frame-Options", "deny"));
    }

    // Security headers must also be present on successful responses.
    // This confirms the headers are applied before the filter chain runs, not just on error paths.
    @Test
    void validToken_responseAlsoHasSecurityHeaders() throws Exception {
        AuthenticatedUser user = new AuthenticatedUser(1L, 10L, "USER", null);
        when(nodeAuthClient.validate("good.token"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        mockMvc.perform(get("/ping")
                        .header("Authorization", "Bearer good.token"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Content-Type-Options", "nosniff"))
                .andExpect(header().string("X-Frame-Options", "deny"));
    }

    // --- Role-based authorization (403) tests ---

    // A user with role USER trying to reach an ADMIN-only endpoint must be denied.
    // They are authenticated (token is valid) but not authorized (wrong role).
    // This is 403 Forbidden, not 401 — the distinction matters.
    @Test
    void userRole_accessingAdminEndpoint_returns403() throws Exception {
        AuthenticatedUser user = new AuthenticatedUser(1L, 10L, "USER", null);
        when(nodeAuthClient.validate("user.token"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        mockMvc.perform(get("/admin/ping")
                        .header("Authorization", "Bearer user.token"))
                .andExpect(status().isForbidden());
    }

    // A user with role ADMIN must be allowed through to an ADMIN-only endpoint.
    // This confirms the role check passes when the role matches.
    @Test
    void adminRole_accessingAdminEndpoint_returns200() throws Exception {
        AuthenticatedUser admin = new AuthenticatedUser(2L, 10L, "ADMIN", null);
        when(nodeAuthClient.validate("admin.token"))
                .thenReturn(NodeAuthClient.ValidationResult.success(admin));

        mockMvc.perform(get("/admin/ping")
                        .header("Authorization", "Bearer admin.token"))
                .andExpect(status().isOk())
                .andExpect(content().string("admin pong"));
    }

    // An endpoint with no @RequiresRole annotation must be accessible to any authenticated user.
    // Not every endpoint needs to be restricted — only the ones that explicitly say so.
    @Test
    void anyAuthenticatedUser_canAccessUnrestrictedEndpoint() throws Exception {
        AuthenticatedUser user = new AuthenticatedUser(1L, 10L, "USER", null);
        when(nodeAuthClient.validate("user.token"))
                .thenReturn(NodeAuthClient.ValidationResult.success(user));

        mockMvc.perform(get("/ping")
                        .header("Authorization", "Bearer user.token"))
                .andExpect(status().isOk());
    }

    // A request with no token hitting an admin endpoint must get 401, not 403.
    // 401 = not authenticated (filter blocks it before the role check even runs).
    // 403 = authenticated but wrong role (interceptor blocks it after the filter passes).
    // This confirms both layers work independently and in the correct order.
    @Test
    void noToken_onAdminEndpoint_returns401_notForbidden() throws Exception {
        mockMvc.perform(get("/admin/ping"))
                .andExpect(status().isUnauthorized());
    }
}
