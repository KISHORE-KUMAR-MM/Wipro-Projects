package com.example.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * API Gateway Configuration
 * 
 * Configures routing rules for the Spring Cloud Gateway.
 * Defines routes from client requests to appropriate microservices
 * using service discovery (Eureka).
 * 
 * Routes:
 * - /api/auth/** → USER-SERVICE (authentication endpoints)
 * - /api/users/** → USER-SERVICE (user management)
 * - /api/questions/** → QA-SERVICE (question operations)
 * - /api/answers/** → QA-SERVICE (answer operations)
 * - /api/admin/** → ADMIN-SERVICE (admin operations)
 * - /api/chat/** → CHAT-SERVICE (chat operations)
 * - /api/email/** → EMAIL-NOTIFICATION-SERVICE (email operations)
 * 
 * Load Balancing:
 * - Uses "lb://" prefix for load-balanced routing via Eureka
 * 
 * @author DoConnect Team
 */
@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service Routes
                .route("user-service-auth", r -> r
                        .path("/api/auth/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://USER-SERVICE"))
                
                .route("user-service-users", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://USER-SERVICE"))
                
                // QA Service Routes
                .route("qa-service-questions", r -> r
                        .path("/api/questions/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://QA-SERVICE"))
                
                .route("qa-service-answers", r -> r
                        .path("/api/answers/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://QA-SERVICE"))
                
                // Admin Service Routes
                .route("admin-service", r -> r
                        .path("/api/admin/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://ADMIN-SERVICE"))
                
                // Chat Service Routes
                .route("chat-service", r -> r
                        .path("/api/chat/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://CHAT-SERVICE"))
                
                // Email Notification Service Routes
                .route("email-service", r -> r
                        .path("/api/email/**")
                        .filters(f -> f
                                .preserveHostHeader()
                                .stripPrefix(0))
                        .uri("lb://EMAIL-NOTIFICATION-SERVICE"))
                
                .build();
    }
}

