package com.example.user.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * User Entity
 * 
 * JPA entity representing a user in the system.
 * Maps to the "user" table in the database.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - username: Unique username (4-20 characters, alphanumeric and underscore)
 * - email: Unique email address
 * - password: BCrypt-encoded password
 * - fullName: User's full name
 * - role: User role (ROLE_USER or ROLE_ADMIN)
 * - status: User status (ACTIVE or INACTIVE)
 * 
 * @author DoConnect Team
 */
@Entity
@Table(name = "user") // Maps to "user" table in database
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok: Generates no-args constructor
@AllArgsConstructor // Lombok: Generates all-args constructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name")   
    private String fullName;

    @Column(nullable = false)
    private String role;

    private String status = "ACTIVE"; 
}
