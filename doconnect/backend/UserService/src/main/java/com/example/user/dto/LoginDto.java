package com.example.user.dto;

import lombok.Data;

/**
 * Login Data Transfer Object
 * 
 * DTO for user login request data.
 * Used to receive login credentials from client.
 * 
 * Fields:
 * - username: User's username
 * - password: User's plain text password (will be validated against hashed password)
 * 
 * @author DoConnect Team
 */
@Data
public class LoginDto {
    /** User's username for authentication */
    private String username;
    
    /** User's password for authentication */
    private String password;
}
