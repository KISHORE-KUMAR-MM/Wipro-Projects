package com.example.user.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security Configuration
 * 
 * Configures security settings for the User Service microservice.
 * Defines endpoint access rules, JWT filter integration, and session management.
 * 
 * Security Features:
 * - JWT-based stateless authentication
 * - Role-based access control (RBAC)
 * - Public endpoints for registration/login
 * - Admin-only endpoints for user management
 * - CORS disabled (handled by API Gateway)
 * 
 * Endpoint Access:
 * - Public: /api/auth/login, /api/auth/register
 * - Admin Only: /api/users/all, /api/users/status/**
 * - Authenticated: All other endpoints
 * 
 * @author DoConnect Team
 */
@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    /**
     * Constructor for Security Configuration
     * 
     * @param jwtFilter JWT authentication filter to apply to requests
     */
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    /**
     * Configures the security filter chain
     * 
     * @param http HttpSecurity builder
     * @return Configured SecurityFilterChain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            // Disable CSRF (not needed for stateless JWT authentication)
            .csrf(csrf -> csrf.disable())
            // Disable CORS (handled by API Gateway)
            .cors(cors -> cors.disable())
            
            // Configure endpoint authorization
            .authorizeHttpRequests(auth -> auth
                // Public endpoints - no authentication required
                .requestMatchers("/api/auth/login", "/api/auth/register").permitAll()

                // Allow OPTIONS preflight requests for CORS
                .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()

                // Admin-only endpoints
                .requestMatchers("/api/users/all").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/api/users/status/**").hasAuthority("ROLE_ADMIN")

                // User and Admin endpoints
                .requestMatchers("/api/user/**").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")

                // All other endpoints require authentication
                .anyRequest().authenticated()
            )

            // Configure stateless session management (JWT-based)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // Add JWT filter before Spring Security's authentication filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Configures AuthenticationManager bean
     * 
     * @param config AuthenticationConfiguration
     * @return AuthenticationManager instance
     * @throws Exception if configuration fails
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
