package com.example.user.exception;

/**
 * Validation Exception
 * 
 * Thrown when input validation fails (e.g., invalid format, missing required fields).
 * Results in HTTP 400 Bad Request response.
 * 
 * @author DoConnect Team
 */
public class ValidationException extends RuntimeException {
    /**
     * Constructor for ValidationException
     * 
     * @param message Error message describing the validation failure
     */
    public ValidationException(String message) {
        super(message);
    }
}
