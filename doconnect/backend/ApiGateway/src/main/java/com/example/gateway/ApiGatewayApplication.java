package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway Application (Legacy/Alternative)
 * 
 * Alternative API Gateway application class.
 * Note: This may be a duplicate or legacy version of ApiGatewayServerApplication.
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@SpringBootApplication // Marks this as a Spring Boot application
public class ApiGatewayApplication {

    /**
     * Main entry point for the API Gateway application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

}
