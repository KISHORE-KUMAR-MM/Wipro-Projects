package com.example.user.dto;

import lombok.Data;

/**
 * Registration Data Transfer Object
 * 
 * DTO for user registration request data.
 * Used to receive new user information from client during registration.
 * 
 * Fields:
 * - username: Desired username (must be unique, 4-20 characters)
 * - email: User's email address (must be unique, valid format)
 * - password: Plain text password (will be hashed before storage)
 * - fullName: User's full name
 * - role: User role (USER or ADMIN, defaults to USER)
 * 
 * @author DoConnect Team
 */
@Data
public class RegisterDto {
    /** Desired username (unique, 4-20 alphanumeric characters) */
    private String username;
    
    /** User's email address (unique, valid email format) */
    private String email;
    
    /** Plain text password (minimum 6 characters) */
    private String password;
    
    /** User's full name */
    private String fullName;
    
    /** User role (USER or ADMIN) */
    private String role;
}
