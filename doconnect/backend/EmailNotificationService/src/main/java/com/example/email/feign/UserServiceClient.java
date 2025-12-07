package com.example.email.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * User Service Feign Client for Email Notification Service
 * 
 * Feign client interface for communicating with the User Service.
 * Provides methods to retrieve user information for email notifications.
 * 
 * Endpoints:
 * - GET /api/users/username/{username} - Get user by username (to retrieve email)
 * 
 * @author DoConnect Team
 */
@FeignClient(name = "USER-SERVICE") // Service name registered with Eureka
public interface UserServiceClient {

    @GetMapping("/api/users/username/{username}")
    UserDto getUserByUsername(@PathVariable String username);
}

