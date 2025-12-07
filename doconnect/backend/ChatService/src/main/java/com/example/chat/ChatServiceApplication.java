package com.example.chat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Chat Service Application
 * 
 * Main Spring Boot application class for the Chat Service microservice.
 * This service handles real-time chat functionality using WebSocket (STOMP protocol).
 * 
 * Features:
 * - Real-time messaging via WebSocket
 * - Chat history persistence
 * - Session management
 * - Integration with Eureka service discovery
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@EnableDiscoveryClient // Enables service registration with Eureka
@SpringBootApplication // Marks this as a Spring Boot application
public class ChatServiceApplication {

    /**
     * Main entry point for the Chat Service application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ChatServiceApplication.class, args);
    }
}

