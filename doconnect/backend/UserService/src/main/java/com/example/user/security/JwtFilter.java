package com.example.user.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * JWT Authentication Filter
 * 
 * Servlet filter that intercepts HTTP requests to validate JWT tokens.
 * Extracts JWT from Authorization header, validates it, and sets Spring Security
 * authentication context for authorized requests.
 * 
 * Flow:
 * 1. Checks if request path is public (login/register) - allows without token
 * 2. Extracts Bearer token from Authorization header
 * 3. Validates token and extracts username/role claims
 * 4. Sets authentication in SecurityContext for authorized requests
 * 
 * Security:
 * - Public endpoints: /api/auth/login, /api/auth/register
 * - All other endpoints require valid JWT token
 * - Token validation failures are logged but don't block request (handled by SecurityConfig)
 * 
 * @author DoConnect Team
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    /**
     * Constructor for JWT Filter
     * 
     * @param jwtUtil JWT utility for token validation and claim extraction
     */
    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * Filters HTTP requests to validate JWT tokens
     * 
     * @param request HTTP servlet request
     * @param response HTTP servlet response
     * @param chain Filter chain to continue request processing
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Allow public endpoints without authentication
        if (path.equals("/api/auth/login") || path.equals("/api/auth/register")) {
            chain.doFilter(request, response);
            return;
        }

        // Extract JWT token from Authorization header
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // Remove "Bearer " prefix

            try {
                // Extract claims from JWT token
                var claims = jwtUtil.extractClaims(token);

                String username = claims.get("username", String.class);
                String role = claims.get("role", String.class);

                // Set authentication in Spring Security context if not already set
                if (username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                    // Create authentication token with username and role
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    username,
                                    null, // No credentials needed (stateless)
                                    Collections.singleton(() -> role) // Single role authority
                            );

                    // Set request details for authentication
                    authentication.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    // Set authentication in security context
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }

            } catch (Exception e) {
                // Log validation failure but continue filter chain
                // SecurityConfig will handle unauthorized requests
                System.out.println("JWT validation failed: " + e.getMessage());
            }
        }

        // Continue filter chain
        chain.doFilter(request, response);
    }
}
