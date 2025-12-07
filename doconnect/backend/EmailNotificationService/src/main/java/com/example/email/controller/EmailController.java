package com.example.email.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.email.dto.EmailRequest;
import com.example.email.dto.EmailToAdminsRequest;
import com.example.email.dto.EmailToUserRequest;
import com.example.email.service.EmailService;

/**
 * Email Controller
 * 
 * REST controller for email notification operations.
 * Provides endpoints for sending emails to users, admins, and specific email addresses.
 * 
 * Endpoints:
 * - POST /api/email/send - Send email to a specific email address
 * - POST /api/email/send-to-admins - Send email to all configured admins
 * - POST /api/email/send-to-user - Send email to a user by username
 * - GET /api/email/test - Test endpoint to verify email service configuration
 * 
 * @author DoConnect Team
 */
@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    // Send email to specific email address
    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request) {
        try {
            emailService.sendEmail(request.getTo(), request.getSubject(), request.getBody());
            return ResponseEntity.ok("Email sent successfully to: " + request.getTo());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to send email: " + e.getMessage());
        }
    }

    // Send email to all admins
    @PostMapping("/send-to-admins")
    public ResponseEntity<String> sendToAdmins(@RequestBody EmailToAdminsRequest request) {
        try {
            emailService.sendToAdmins(request.getSubject(), request.getBody());
            return ResponseEntity.ok("Email sent to all admins successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to send email to admins: " + e.getMessage());
        }
    }

    // Send email to user by username
    @PostMapping("/send-to-user")
    public ResponseEntity<String> sendToUser(@RequestBody EmailToUserRequest request) {
        try {
            emailService.sendToUser(request.getUsername(), request.getSubject(), request.getBody());
            return ResponseEntity.ok("Email sent to user: " + request.getUsername());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to send email to user: " + e.getMessage());
        }
    }

    // Test endpoint
    @GetMapping("/test")
    public ResponseEntity<String> sendTestEmail(@RequestParam String toEmail) {
        try {
            String subject = "DoConnect Email Service Test";
            String body =
                    "Hello,\n\n" +
                    "This is a test email to verify that the DoConnect email service " +
                    "is working correctly.\n\n" +
                    "If you received this email, SMTP configuration is successful!\n\n" +
                    "Regards,\nDoConnect System";

            emailService.sendEmail(toEmail, subject, body);
            return ResponseEntity.ok("Test email sent to: " + toEmail);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to send test email: " + e.getMessage());
        }
    }
}

