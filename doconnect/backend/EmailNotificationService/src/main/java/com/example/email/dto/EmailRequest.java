package com.example.email.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Email Request Data Transfer Object
 * 
 * DTO for sending email to a specific email address.
 * Used in email sending requests.
 * 
 * Fields:
 * - to: Recipient email address
 * - subject: Email subject line
 * - body: Email body content
 * 
 * @author DoConnect Team
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailRequest {
    /** Recipient email address */
    private String to;
    
    /** Email subject line */
    private String subject;
    
    /** Email body content */
    private String body;
}

