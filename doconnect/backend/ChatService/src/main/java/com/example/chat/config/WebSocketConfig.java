package com.example.chat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocket Configuration
 * 
 * Configures WebSocket and STOMP messaging for real-time chat functionality.
 * Sets up message broker, destination prefixes, and WebSocket endpoint.
 * 
 * Configuration:
 * - Message broker: Simple in-memory broker on /topic
 * - Application destination prefix: /app
 * - WebSocket endpoint: /ws (with SockJS fallback)
 * - CORS: Allows all origins for WebSocket connections
 * 
 * @author DoConnect Team
 */
@Configuration
@EnableWebSocketMessageBroker // Enables WebSocket message handling with STOMP
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}

