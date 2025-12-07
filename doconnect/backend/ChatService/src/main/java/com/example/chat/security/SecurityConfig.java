package com.example.chat.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

/**
 * Spring Security Configuration for Chat Service
 * 
 * Configures security settings for the Chat Service microservice.
 * Chat endpoints are public to allow real-time communication without authentication.
 * 
 * Endpoint Access:
 * - Public: /api/chat/**, /ws/** (WebSocket endpoint)
 * - Authenticated: All other endpoints
 * 
 * @author DoConnect Team
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(cs -> cs.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/chat/**", "/ws/**").permitAll()
                .anyRequest().authenticated()
            )
            .sessionManagement(sm ->
                sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        return http.build();
    }
}

