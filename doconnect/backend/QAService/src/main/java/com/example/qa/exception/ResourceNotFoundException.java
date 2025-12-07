package com.example.qa.exception;

/**
 * Resource Not Found Exception for QA Service
 * 
 * Thrown when a requested resource (question or answer) cannot be found.
 * Results in HTTP 404 Not Found response.
 * 
 * @author DoConnect Team
 */
public class ResourceNotFoundException extends RuntimeException {
    /**
     * Constructor for ResourceNotFoundException
     * 
     * @param message Error message indicating resource not found
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
