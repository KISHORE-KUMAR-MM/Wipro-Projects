package com.example.qa.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * User Service Feign Client
 * 
 * Feign client interface for communicating with the User Service.
 * Provides methods to retrieve user information from the User Service.
 * 
 * Endpoints:
 * - GET /api/users/username/{username} - Get user by username
 * 
 * @author DoConnect Team
 */
@FeignClient(name = "USER-SERVICE") // Service name registered with Eureka
public interface UserClient {

    @GetMapping("/api/users/username/{username}")
    UserDto getUserByUsername(@PathVariable String username);

}
