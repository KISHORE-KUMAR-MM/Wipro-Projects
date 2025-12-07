package com.example.user.exception;

/**
 * Email Already Exists Exception
 * 
 * Thrown when attempting to register a user with an email address that already exists.
 * Results in HTTP 409 Conflict response.
 * 
 * @author DoConnect Team
 */
public class EmailAlreadyExistsException extends RuntimeException {
    /**
     * Constructor for EmailAlreadyExistsException
     * 
     * @param message Error message indicating email already exists
     */
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
