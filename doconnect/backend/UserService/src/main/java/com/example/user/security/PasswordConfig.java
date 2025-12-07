package com.example.user.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Password Encoding Configuration
 * 
 * Configures password encoding strategy for the application.
 * Uses BCrypt for secure password hashing with salt.
 * 
 * BCrypt Features:
 * - Automatic salt generation
 * - Configurable strength (default: 10 rounds)
 * - One-way hashing (passwords cannot be decrypted)
 * - Slow by design (prevents brute force attacks)
 * 
 * @author DoConnect Team
 */
@Configuration
public class PasswordConfig {

    /**
     * Creates BCrypt password encoder bean
     * 
     * @return BCryptPasswordEncoder instance for password hashing
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
