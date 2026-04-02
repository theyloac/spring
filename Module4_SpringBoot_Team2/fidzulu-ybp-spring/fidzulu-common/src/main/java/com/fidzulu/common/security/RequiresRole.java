package com.fidzulu.common.security;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Restricts a controller method or class to users with one of the specified roles.
 *
 * Evaluated by RoleAuthorizationInterceptor after JWT authentication passes.
 * Returns 403 Forbidden if the authenticated user's role is not in the list.
 *
 * Method-level annotation takes precedence over class-level.
 *
 * Usage:
 *   @RequiresRole("ADMIN")
 *   @RequiresRole({"ADMIN", "MANAGER"})
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiresRole {
    String[] value();
}
