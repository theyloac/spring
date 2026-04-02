package com.fidzulu.common.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

/**
 * Enforces role-based authorization after JWT authentication has passed.
 *
 * Runs after JwtAuthenticationFilter — the AuthenticatedUser is already in
 * AuthContextHolder by the time this interceptor executes.
 *
 * Logic:
 *   - No @RequiresRole on the method or class → allow (any authenticated user)
 *   - @RequiresRole present → user's role must be in the allowed list, else 403
 *   - Method-level annotation takes precedence over class-level
 */
public class RoleAuthorizationInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(RoleAuthorizationInterceptor.class);

    private final AuthContextHolder authContextHolder;

    public RoleAuthorizationInterceptor(AuthContextHolder authContextHolder) {
        this.authContextHolder = authContextHolder;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        RequiresRole annotation = resolveAnnotation(handlerMethod);

        if (annotation == null) {
            return true;
        }

        AuthenticatedUser user = authContextHolder.get();

        if (user == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Not authenticated");
            return false;
        }

        boolean authorized = Arrays.asList(annotation.value()).contains(user.role());

        if (!authorized) {
            log.warn("Access denied: userId={} with role={} attempted {} {}",
                    user.userId(), user.role(), request.getMethod(), request.getRequestURI());
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Insufficient role");
            return false;
        }

        return true;
    }

    /**
     * Method-level annotation takes precedence over class-level.
     */
    private RequiresRole resolveAnnotation(HandlerMethod handlerMethod) {
        RequiresRole methodLevel = handlerMethod.getMethodAnnotation(RequiresRole.class);
        if (methodLevel != null) {
            return methodLevel;
        }
        return handlerMethod.getBeanType().getAnnotation(RequiresRole.class);
    }
}
