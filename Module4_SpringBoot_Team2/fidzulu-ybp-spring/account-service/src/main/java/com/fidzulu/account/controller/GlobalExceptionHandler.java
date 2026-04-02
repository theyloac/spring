package com.fidzulu.account.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fidzulu.common.exception.EntityNotFoundException;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;

@ControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Handles DuplicateKeyException (e.g., unique constraint violations for accId).
     * Returns 409 Conflict for duplicate accId or other unique constraint violations.
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<String> handleDuplicateKeyException(DuplicateKeyException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Account could not be created due to a data conflict.");
    }

    /**
     * Handles other DataIntegrityViolationException (fallback for other data integrity issues).
     * Returns 400 Bad Request for any other data integrity violations that are not specifically handled by DuplicateKeyException.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        return ResponseEntity.badRequest().body("Invalid input data");
    }

    /**
     * Handles validation errors for @Valid annotated request bodies.
     * Returns 400 Bad Request with a generic message to avoid leaking field names.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body("Invalid request: required fields are missing or invalid.");
    }

    /**
     * Handles cases where an entity is not found in the database.
     * Returns 404 Not Found with the exception message.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFoundException(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
