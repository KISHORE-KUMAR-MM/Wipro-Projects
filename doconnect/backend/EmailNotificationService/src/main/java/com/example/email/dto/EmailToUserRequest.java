package com.example.email.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Email To User Request Data Transfer Object
 * 
 * DTO for sending email to a user by username.
 * The service will look up the user's email address from User Service.
 * 
 * Fields:
 * - username: Username of the recipient (email will be looked up)
 * - subject: Email subject line
 * - body: Email body content
 * 
 * @author DoConnect Team
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailToUserRequest {
    /** Username of the recipient (email address will be retrieved from User Service) */
    private String username;
    
    /** Email subject line */
    private String subject;
    
    /** Email body content */
    private String body;
}

