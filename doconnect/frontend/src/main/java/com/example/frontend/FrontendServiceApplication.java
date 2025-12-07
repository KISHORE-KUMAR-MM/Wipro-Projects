package com.example.frontend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Frontend Service Application
 * 
 * Main Spring Boot application class for serving static frontend files.
 * This service hosts the HTML, CSS, and JavaScript files for the DoConnect web application.
 * 
 * Features:
 * - Serves static resources (HTML, CSS, JavaScript)
 * - Provides frontend pages for user and admin interfaces
 * 
 * @author DoConnect Team
 * @version 1.0
 */
@SpringBootApplication // Marks this as a Spring Boot application
public class FrontendServiceApplication {

    /**
     * Main entry point for the Frontend Service application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(FrontendServiceApplication.class, args);
    }

}

