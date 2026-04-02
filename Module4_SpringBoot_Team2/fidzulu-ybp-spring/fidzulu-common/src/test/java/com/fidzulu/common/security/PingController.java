package com.fidzulu.common.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Minimal controller used only in web layer tests.
 * Provides one open and one role-restricted endpoint to verify filter and interceptor behaviour.
 */
@RestController
class PingController {

    @GetMapping("/ping")
    String ping() {
        return "pong";
    }

    @GetMapping("/admin/ping")
    @RequiresRole("ADMIN")
    String adminPing() {
        return "admin pong";
    }
}
