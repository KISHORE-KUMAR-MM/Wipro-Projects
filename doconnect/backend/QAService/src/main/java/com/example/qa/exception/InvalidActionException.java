package com.example.qa.exception;

/**
 * Invalid Action Exception for QA Service
 * 
 * Thrown when an invalid action is attempted (e.g., approving already approved question).
 * Results in HTTP 400 Bad Request response.
 * 
 * @author DoConnect Team
 */
public class InvalidActionException extends RuntimeException {
    /**
     * Constructor for InvalidActionException
     * 
     * @param message Error message indicating the invalid action
     */
    public InvalidActionException(String message) {
        super(message);
    }
}
