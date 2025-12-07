package com.example.admin.feign;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * User Service Feign Client for Admin Service
 * 
 * Feign client interface for communicating with the User Service.
 * Provides methods to manage users and authenticate admins.
 * 
 * Endpoints:
 * - PUT /api/users/status/{id} - Update user status
 * - GET /api/users/all - Get all users
 * - POST /api/auth/login - Authenticate user (for admin login)
 * 
 * @author DoConnect Team
 */
@FeignClient(name = "USER-SERVICE") // Service name registered with Eureka
public interface UserServiceClient {

    @PutMapping("/api/users/status/{id}")
    Object updateStatus(@PathVariable Long id, @RequestBody Object body);

    @GetMapping("/api/users/all")
    Object getAllUsers();

    @PostMapping("/api/auth/login")
    Map<String, Object> login(@RequestBody Map<String, String> body);
}
