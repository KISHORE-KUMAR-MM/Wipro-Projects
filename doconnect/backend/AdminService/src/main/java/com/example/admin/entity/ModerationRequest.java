package com.example.admin.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Moderation Request Entity
 * 
 * JPA entity representing a moderation request.
 * Maps to the "moderation_requests" table in the database.
 * Tracks moderation requests for questions and answers.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - requestType: Type of request (QUESTION, ANSWER)
 * - requestId: ID of the question or answer being moderated
 * - status: Status of the moderation request (PENDING, APPROVED, REJECTED)
 * - createdAt: Timestamp when the request was created
 * 
 * @author DoConnect Team
 */
@Entity
@Table(name = "moderation_requests") // Maps to "moderation_requests" table in database
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok: Generates no-args constructor
@AllArgsConstructor // Lombok: Generates all-args constructor
public class ModerationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestType; 

    private Long requestId;   

    private String status;     

    private String createdAt = String.valueOf(java.time.LocalDateTime.now());
}
