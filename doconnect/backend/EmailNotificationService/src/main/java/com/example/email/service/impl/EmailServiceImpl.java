package com.example.email.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.email.feign.UserServiceClient;
import com.example.email.feign.UserDto;
import com.example.email.service.EmailService;

/**
 * Email Service Implementation
 * 
 * Implementation of EmailService providing email sending functionality.
 * Uses JavaMailSender for SMTP email delivery and integrates with User Service
 * to retrieve user email addresses.
 * 
 * Features:
 * - SMTP email sending via JavaMailSender
 * - Integration with User Service for user email lookup
 * - Bulk email to admins
 * - Error handling and logging
 * 
 * Configuration:
 * - admin.emails: Comma-separated list of admin email addresses
 * - email.from: Sender email address
 * 
 * @author DoConnect Team
 */
@Service
public class EmailServiceImpl implements EmailService {

    @Value("${admin.emails}")
    private String adminEmails;

    @Value("${email.from}")
    private String fromEmail;

    private final JavaMailSender mailSender;
    private final UserServiceClient userClient;

    public EmailServiceImpl(JavaMailSender mailSender, UserServiceClient userClient) {
        this.mailSender = mailSender;
        this.userClient = userClient;
    }

    @Override
    public void sendToAdmins(String subject, String body) {
        if (adminEmails == null || adminEmails.trim().isEmpty()) {
            System.out.println("No admin emails configured. Skipping email notification.");
            return;
        }

        for (String email : adminEmails.split(",")) {
            sendEmail(email.trim(), subject, body);
        }
    }

    @Override
    public void sendToUser(String username, String subject, String body) {
        try {
            UserDto user = userClient.getUserByUsername(username);

            if (user == null || user.getEmail() == null) {
                System.err.println("User email not found for: " + username);
                return;
            }

            sendEmail(user.getEmail(), subject, body);
        } catch (Exception e) {
            System.err.println("Failed to get user email for username: " + username + " - " + e.getMessage());
        }
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(fromEmail);
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            mailSender.send(msg);
            System.out.println("Email sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("Failed to send email to " + to + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}

