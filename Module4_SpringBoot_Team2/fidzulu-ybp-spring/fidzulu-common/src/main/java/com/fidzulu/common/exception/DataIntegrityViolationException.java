package com.fidzulu.common.exception;

/**
 * Thrown when an operation would violate data integrity constraints.
 */
public class DataIntegrityViolationException extends RuntimeException {
    public DataIntegrityViolationException(String message) {
        super(message);
    }
}
