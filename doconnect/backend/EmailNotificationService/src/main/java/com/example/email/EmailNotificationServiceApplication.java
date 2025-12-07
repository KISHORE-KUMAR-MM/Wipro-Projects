package com.example.email;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Email Notification Service Application
 * 
 * Main Spring Boot application class for the Email Notification Service microservice.
 * This service handles sending email notifications to users and admins.
 * 
 * Features:
 * - Email sending functionality
 * - User notification emails
 * - Admin notification emails
 * - Integration with User Service via Feign client
 * - Integration with Eureka service discovery
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@SpringBootApplication // Marks this as a Spring Boot application
@EnableDiscoveryClient // Enables service registration with Eureka
@EnableFeignClients // Enables Feign clients for inter-service communication
public class EmailNotificationServiceApplication {
    /**
     * Main entry point for the Email Notification Service application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(EmailNotificationServiceApplication.class, args);
    }
}

