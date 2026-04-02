package com.fidzulu.common.utils;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks classes that should be excluded from JaCoCo code coverage reports.
 * Apply to Spring Boot Application classes and other generated/boilerplate code.
 * <p>
 * Follows the starter repo convention from Repo-Module4-FidZulu-SpringBoot-Starter.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface Generated {
}
