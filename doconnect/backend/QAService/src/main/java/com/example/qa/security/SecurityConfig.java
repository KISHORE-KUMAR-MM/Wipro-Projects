package com.example.qa.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

/**
 * Spring Security Configuration for QA Service
 * 
 * Configures security settings for the QA Service microservice.
 * Defines endpoint access rules, JWT filter integration, and session management.
 * 
 * Endpoint Access:
 * - Public: /api/auth/**
 * - Admin Only: /api/admin/**
 * - Authenticated: /api/questions/**, /api/answers/**
 * 
 * @author DoConnect Team
 */
@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(cs -> cs.disable())
            .cors(cors -> cors.disable())   //
            .authorizeHttpRequests(auth -> auth

                // Public (if needed)
                .requestMatchers("/api/auth/**").permitAll()

                // Admin
                .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")

                // Q&A for User & Admin
                .requestMatchers("/api/questions/**", "/api/answers/**")
                    .hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")

                // Everything else requires authentication
                .anyRequest().authenticated()
            )

            .sessionManagement(sm ->
                sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager manager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
