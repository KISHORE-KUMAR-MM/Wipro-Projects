package com.example.email.feign;

import lombok.Data;

/**
 * User DTO for Feign Client
 * 
 * Data Transfer Object representing user information received from User Service.
 * Used when communicating with User Service via Feign client to retrieve
 * user email addresses for notifications.
 * 
 * Fields:
 * - id: User's unique identifier
 * - username: User's username
 * - email: User's email address
 * - fullName: User's full name
 * - role: User's role
 * 
 * @author DoConnect Team
 */
@Data
public class UserDto {
    /** User's unique identifier */
    private Long id;
    
    /** User's username */
    private String username;
    
    /** User's email address */
    private String email;
    
    /** User's full name */
    private String fullName;
    
    /** User's role */
    private String role;
}

