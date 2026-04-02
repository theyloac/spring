package com.fidzulu.common;

import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Minimal bootstrap class required by @WebMvcTest to anchor the Spring context.
 *
 * fidzulu-common is a plain library JAR with no @SpringBootApplication of its own.
 * This class exists only in the test source tree so @WebMvcTest can find it —
 * it is never compiled into the deployable JAR.
 */
@SpringBootApplication
class TestApplication {
}
