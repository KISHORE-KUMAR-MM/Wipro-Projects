package com.example.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * User Service Application
 * 
 * Main Spring Boot application class for the User Service microservice.
 * This service handles user registration, authentication, and user management operations.
 * 
 * Features:
 * - User registration and authentication
 * - JWT token generation
 * - User status management (ACTIVE/INACTIVE)
 * - Integration with Eureka service discovery
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@EnableDiscoveryClient // Enables service registration with Eureka
@SpringBootApplication // Marks this as a Spring Boot application
public class UserServiceApplication {

	/**
	 * Main entry point for the User Service application
	 * 
	 * @param args Command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}

}
