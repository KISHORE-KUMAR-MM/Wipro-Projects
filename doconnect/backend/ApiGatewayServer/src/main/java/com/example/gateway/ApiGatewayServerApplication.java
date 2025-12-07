package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway Server Application
 * 
 * Main Spring Boot application class for the API Gateway.
 * Acts as a single entry point for all client requests, routing them to
 * appropriate microservices using service discovery.
 * 
 * Features:
 * - Request routing to microservices
 * - Load balancing
 * - CORS configuration
 * - Service discovery integration (Eureka)
 * - Centralized API endpoint management
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@SpringBootApplication // Marks this as a Spring Boot application
@EnableDiscoveryClient // Enables service discovery with Eureka
public class ApiGatewayServerApplication {
    /**
     * Main entry point for the API Gateway Server application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayServerApplication.class, args);
    }
}
