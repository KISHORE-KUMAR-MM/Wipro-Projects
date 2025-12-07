package com.example.qa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * QA Service Application
 * 
 * Main Spring Boot application class for the Question & Answer Service microservice.
 * This service handles question and answer management, moderation, and search functionality.
 * 
 * Features:
 * - Question submission and approval workflow
 * - Answer posting and moderation
 * - Question search and filtering
 * - Admin moderation capabilities
 * - Integration with Eureka service discovery
 * - Feign clients for inter-service communication
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@EnableFeignClients // Enables Feign clients for inter-service communication
@EnableDiscoveryClient // Enables service registration with Eureka
@SpringBootApplication // Marks this as a Spring Boot application
public class QaServiceApplication {

	/**
	 * Main entry point for the QA Service application
	 * 
	 * @param args Command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(QaServiceApplication.class, args);
	}

}
