package com.example.user.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Global Exception Handler
 * 
 * Centralized exception handling for the User Service.
 * Catches and handles all exceptions thrown by controllers, converting them
 * to appropriate HTTP responses with error messages.
 * 
 * Handles:
 * - UserAlreadyExistsException (409 Conflict)
 * - EmailAlreadyExistsException (409 Conflict)
 * - InvalidCredentialsException (401 Unauthorized)
 * - ValidationException (400 Bad Request)
 * - ResourceNotFoundException (404 Not Found)
 * - General Exception (500 Internal Server Error)
 * 
 * @author DoConnect Team
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Creates a standardized error response map
     * 
     * @param msg Error message
     * @return Map containing timestamp and error message
     */
    private Map<String, Object> error(String msg) {
        return Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "error", msg
        );
    }

    /**
     * Handles UserAlreadyExistsException
     * Returns 409 Conflict status
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<?> handleUserExists(UserAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error(ex.getMessage()));
    }

    /**
     * Handles EmailAlreadyExistsException
     * Returns 409 Conflict status
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<?> handleEmailExists(EmailAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error(ex.getMessage()));
    }

    /**
     * Handles InvalidCredentialsException
     * Returns 401 Unauthorized status
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<?> handleInvalidCredentials(InvalidCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error(ex.getMessage()));
    }

    /**
     * Handles ValidationException
     * Returns 400 Bad Request status
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidation(ValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error(ex.getMessage()));
    }

    /**
     * Handles ResourceNotFoundException
     * Returns 404 Not Found status
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error(ex.getMessage()));
    }

    /**
     * Handles all other unhandled exceptions
     * Returns 500 Internal Server Error status
     * Logs exception stack trace for debugging
     * 
     * @param ex The exception that was thrown
     * @return ResponseEntity with generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneral(Exception ex) {
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error("Internal Server Error"));
    }
}
