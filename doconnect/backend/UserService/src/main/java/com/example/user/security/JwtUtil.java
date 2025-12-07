package com.example.user.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT Utility Class
 * 
 * Provides JWT token generation and validation functionality.
 * Handles token creation with username and role claims, and token parsing
 * for authentication purposes.
 * 
 * Token Structure:
 * - Claims: username, role
 * - Issued at: Current timestamp
 * - Expiration: 1 hour from issuance
 * - Algorithm: HS256 (HMAC SHA-256)
 * 
 * Security:
 * - Uses secret key from application properties
 * - Tokens are signed to prevent tampering
 * - Tokens expire after 1 hour for security
 * 
 * @author DoConnect Team
 */
@Component
public class JwtUtil {

    private final SecretKey secretKey;

    /**
     * Constructor for JWT Utility
     * 
     * @param secret Secret key for signing tokens (from application.properties)
     */
    public JwtUtil(@Value("${jwt.secret}") String secret) {
        // Convert secret string to HMAC SHA-256 key
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Generates a JWT token for a user
     * 
     * @param username Username to include in token claims
     * @param role User role (ROLE_USER or ROLE_ADMIN) to include in token claims
     * @return JWT token string
     */
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .claim("username", username) // Add username claim
                .claim("role", role) // Add role claim
                .setIssuedAt(new Date()) // Set issuance timestamp
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // Expire in 1 hour (3600000 ms)
                .signWith(secretKey, SignatureAlgorithm.HS256) // Sign with HMAC SHA-256
                .compact(); // Build and return token string
    }

    /**
     * Extracts and validates claims from a JWT token
     * 
     * @param token JWT token string to parse
     * @return Claims object containing username, role, and other token data
     * @throws JwtException if token is invalid, expired, or tampered with
     */
    public Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey) // Set signing key for validation
                .build()
                .parseClaimsJws(token) // Parse and validate token
                .getBody(); // Extract claims
    }
}
