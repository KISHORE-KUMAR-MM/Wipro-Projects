package com.example.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Eureka Server Application
 * 
 * Main Spring Boot application class for the Eureka Service Discovery Server.
 * Provides service registry and discovery for all microservices in the system.
 * 
 * Features:
 * - Service registration and discovery
 * - Health monitoring
 * - Load balancing support
 * - Service instance management
 * 
 * All microservices register themselves with this server, and the API Gateway
 * uses it to discover and route requests to available service instances.
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@SpringBootApplication // Marks this as a Spring Boot application
@EnableEurekaServer // Enables Eureka server functionality
public class EurekaServerApplication {

    /**
     * Main entry point for the Eureka Server application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
