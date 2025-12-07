package com.example.user.exception;

/**
 * Invalid Credentials Exception
 * 
 * Thrown when login credentials are invalid (wrong username or password).
 * Results in HTTP 401 Unauthorized response.
 * 
 * @author DoConnect Team
 */
public class InvalidCredentialsException extends RuntimeException {
    /**
     * Constructor for InvalidCredentialsException
     * 
     * @param message Error message indicating invalid credentials
     */
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
