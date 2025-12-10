package com.example.admin;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Admin Service Application
 * 
 * Main Spring Boot application class for the Admin Service microservice.
 * This service handles admin authentication and provides centralized admin operations.
 * 
 * Features:
 * - Admin authentication
 * - Admin action logging
 * - Integration with other services via Feign clients
 * - Integration with Eureka service discovery
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@EnableFeignClients // Enables Feign clients for inter-service communication
@EnableDiscoveryClient // Enables service registration with Eureka
@SpringBootApplication // Marks this as a Spring Boot application
@EntityScan(basePackages = "com.example.admin.entity")                 
@EnableJpaRepositories(basePackages = "com.example.admin.repository")
public class AdminServiceApplication {

	/**
	 * Main entry point for the Admin Service application
	 * 
	 * @param args Command line arguments
	 */
	public static void main(String[] args) {
		SpringApplication.run(AdminServiceApplication.class, args);
	}

}
