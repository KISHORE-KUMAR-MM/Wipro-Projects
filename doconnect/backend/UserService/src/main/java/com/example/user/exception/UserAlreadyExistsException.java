package com.example.user.exception;

/**
 * User Already Exists Exception
 * 
 * Thrown when attempting to register a user with a username that already exists.
 * Results in HTTP 409 Conflict response.
 * 
 * @author DoConnect Team
 */
public class UserAlreadyExistsException extends RuntimeException {
    /**
     * Constructor for UserAlreadyExistsException
     * 
     * @param message Error message indicating username already exists
     */
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
