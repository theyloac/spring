package com.fidzulu.common.security;

import com.fidzulu.common.config.OpenApiConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Auto-configures JWT security and Swagger UI for every microservice
 * that has fidzulu-common on its classpath.
 *
 * Registered via META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
 * so no @Import or @ComponentScan is needed in each service.
 */
@AutoConfiguration
@Import(OpenApiConfig.class)
public class SecurityAutoConfiguration {

    @Bean
    public AuthContextHolder authContextHolder() {
        return new AuthContextHolder();
    }

    @Bean
    public NodeAuthClient nodeAuthClient(
            RestClient.Builder restClientBuilder,
            @Value("${auth.service.url}") String authServiceUrl,
            @Value("${auth.validate.path}") String validatePath) {
        return new NodeAuthClientImpl(restClientBuilder, authServiceUrl, validatePath);
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            NodeAuthClient nodeAuthClient,
            AuthContextHolder authContextHolder) {
        return new JwtAuthenticationFilter(nodeAuthClient, authContextHolder);
    }

    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
            JwtAuthenticationFilter filter) {
        FilterRegistrationBean<JwtAuthenticationFilter> registration = new FilterRegistrationBean<>(filter);
        registration.addUrlPatterns("/*");
        registration.setOrder(1);
        return registration;
    }

    @Bean
    public RoleAuthorizationInterceptor roleAuthorizationInterceptor(AuthContextHolder authContextHolder) {
        return new RoleAuthorizationInterceptor(authContextHolder);
    }

    @Bean
    public WebMvcConfigurer securityWebMvcConfigurer(RoleAuthorizationInterceptor interceptor) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(interceptor);
            }
        };
    }
}
