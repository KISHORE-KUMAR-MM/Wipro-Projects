package com.example.admin.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.admin.feign.UserServiceClient;
import feign.FeignException;

/**
 * Admin Authentication Controller
 * 
 * REST controller for admin authentication operations.
 * Handles admin login by delegating to User Service and verifying admin role.
 * 
 * Endpoints:
 * - POST /api/admin/auth/login - Authenticate admin and get JWT token
 * 
 * Security:
 * - Validates credentials via User Service
 * - Verifies user has ROLE_ADMIN
 * - Returns JWT token for subsequent authenticated requests
 * 
 * @author DoConnect Team
 */
@RestController
@RequestMapping("/api/admin/auth")
public class AdminAuthController {

    private final UserServiceClient userServiceClient;

    @Autowired
    public AdminAuthController(UserServiceClient userServiceClient) {
        this.userServiceClient = userServiceClient;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        try {
            String username = body.get("username");
            String password = body.get("password");

            if (username == null || username.isBlank()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Username cannot be empty"));
            }

            if (password == null || password.isBlank()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Password cannot be empty"));
            }

            // Call UserService to validate login
            Map<String, Object> userData;
            try {
                userData = userServiceClient.login(body);
            } catch (FeignException e) {
                // Handle Feign exceptions (4xx, 5xx from UserService)
                String errorMessage = "Invalid admin credentials";
                
                if (e.status() == 401 || e.status() == 400) {
                    // Try to extract error message from response body
                    try {
                        String responseBody = e.contentUTF8();
                        if (responseBody != null && responseBody.contains("\"error\"")) {
                            // Simple JSON parsing for error message
                            int errorIndex = responseBody.indexOf("\"error\"");
                            if (errorIndex > 0) {
                                int start = responseBody.indexOf("\"", errorIndex + 7) + 1;
                                int end = responseBody.indexOf("\"", start);
                                if (start > 0 && end > start) {
                                    errorMessage = responseBody.substring(start, end);
                                }
                            }
                        }
                    } catch (Exception parseEx) {
                        // Use default message if parsing fails
                    }
                }
                
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", errorMessage));
            }
            
            if (userData != null && userData.containsKey("token")) {
                String role = (String) userData.get("role");
                
                // Verify user has ADMIN role
                if (role == null || !role.equals("ROLE_ADMIN")) {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Map.of("error", "Access denied. Admin privileges required."));
                }
                
                // Return admin login response
                return ResponseEntity.ok(Map.of(
                    "token", userData.get("token"),
                    "username", userData.get("username"),
                    "role", role,
                    "message", "Admin login successful"
                ));
            }
            
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Invalid admin credentials"));
                
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Error during login: " + e.getMessage()));
        }
    }
}

