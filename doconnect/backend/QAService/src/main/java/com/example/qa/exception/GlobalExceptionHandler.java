package com.example.qa.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Global Exception Handler for QA Service
 * 
 * Centralized exception handling for the QA Service.
 * Catches and handles all exceptions thrown by controllers, converting them
 * to appropriate HTTP responses with error messages.
 * 
 * Handles:
 * - ResourceNotFoundException (404 Not Found)
 * - ValidationException (400 Bad Request)
 * - InvalidActionException (400 Bad Request)
 * - General Exception (500 Internal Server Error)
 * 
 * @author DoConnect Team
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> error(String message) {
        return Map.of(
                "timestamp", LocalDateTime.now(),
                "error", message
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> notFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error(ex.getMessage()));
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> validation(ValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error(ex.getMessage()));
    }

    @ExceptionHandler(InvalidActionException.class)
    public ResponseEntity<?> invalid(InvalidActionException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> all(Exception ex) {
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error("Internal server error"));
    }
}
