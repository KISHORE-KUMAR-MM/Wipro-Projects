package com.example.qa.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

/**
 * Email Notification Service Feign Client
 * 
 * Feign client interface for communicating with the Email Notification Service.
 * Provides methods to send email notifications to users and admins.
 * 
 * Endpoints:
 * - POST /api/email/send-to-admins - Send email to all admins
 * - POST /api/email/send-to-user - Send email to a specific user
 * 
 * @author DoConnect Team
 */
@FeignClient(name = "EMAIL-NOTIFICATION-SERVICE") // Service name registered with Eureka
public interface EmailServiceClient {

    @PostMapping("/api/email/send-to-admins")
    String sendToAdmins(@RequestBody Map<String, String> request);

    @PostMapping("/api/email/send-to-user")
    String sendToUser(@RequestBody Map<String, String> request);
}

