package com.example.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * User Data Transfer Object
 * 
 * DTO for transferring user information without exposing sensitive data.
 * Used for API responses to exclude password field.
 * 
 * Fields:
 * - id: User's unique identifier
 * - username: User's username
 * - email: User's email address
 * - fullName: User's full name
 * - role: User's role (ROLE_USER or ROLE_ADMIN)
 * - status: User's status (ACTIVE or INACTIVE)
 * 
 * Note: Password is intentionally excluded for security
 * 
 * @author DoConnect Team
 */
@Data
@AllArgsConstructor
public class UserDto {
    /** User's unique identifier */
    private Long id;
    
    /** User's username */
    private String username;
    
    /** User's email address */
    private String email;
    
    /** User's full name */
    private String fullName;
    
    /** User's role (ROLE_USER or ROLE_ADMIN) */
    private String role;
    
    /** User's status (ACTIVE or INACTIVE) */
    private String status;
}
