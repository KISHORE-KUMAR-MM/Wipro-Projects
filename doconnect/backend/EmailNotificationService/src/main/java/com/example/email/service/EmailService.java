package com.example.email.service;

/**
 * Email Service Interface
 * 
 * Service interface for email notification operations.
 * Defines methods for sending emails to users, admins, and specific addresses.
 * 
 * Operations:
 * - sendToAdmins: Send email to all configured admin email addresses
 * - sendToUser: Send email to a user by username (looks up email from User Service)
 * - sendEmail: Send email to a specific email address
 * 
 * @author DoConnect Team
 */
public interface EmailService {
    /**
     * Sends email to all configured admin email addresses
     * 
     * @param subject Email subject
     * @param body Email body content
     */
    void sendToAdmins(String subject, String body);
    
    /**
     * Sends email to a user by username
     * Looks up user's email address from User Service
     * 
     * @param username Username of the recipient
     * @param subject Email subject
     * @param body Email body content
     */
    void sendToUser(String username, String subject, String body);
    
    /**
     * Sends email to a specific email address
     * 
     * @param to Recipient email address
     * @param subject Email subject
     * @param body Email body content
     */
    void sendEmail(String to, String subject, String body);
}

