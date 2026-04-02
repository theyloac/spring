package com.fidzulu.common.exception;

/**
 * Thrown when a dependent service is unavailable (e.g., inter-service REST call fails).
 */
public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }

    public ServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
