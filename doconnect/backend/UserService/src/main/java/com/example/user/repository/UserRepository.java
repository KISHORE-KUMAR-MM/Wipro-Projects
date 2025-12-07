package com.example.user.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.user.entity.User;

/**
 * User Repository Interface
 * 
 * Spring Data JPA repository for User entity operations.
 * Extends JpaRepository to provide CRUD operations and custom query methods.
 * 
 * Methods:
 * - findByUsername: Find user by unique username
 * - findByEmail: Find user by unique email address
 * 
 * All methods return Optional to handle cases where user may not exist.
 * 
 * @author DoConnect Team
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a user by username
     * 
     * @param username Username to search for
     * @return Optional containing User if found, empty otherwise
     */
    Optional<User> findByUsername(String username);

    /**
     * Finds a user by email address
     * 
     * @param email Email address to search for
     * @return Optional containing User if found, empty otherwise
     */
    Optional<User> findByEmail(String email);
}
