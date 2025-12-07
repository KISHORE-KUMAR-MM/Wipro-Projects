package com.example.email.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Email To Admins Request Data Transfer Object
 * 
 * DTO for sending email to all configured admin email addresses.
 * 
 * Fields:
 * - subject: Email subject line
 * - body: Email body content
 * 
 * Note: Admin email addresses are configured in application.properties
 * 
 * @author DoConnect Team
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailToAdminsRequest {
    /** Email subject line */
    private String subject;
    
    /** Email body content */
    private String body;
}

