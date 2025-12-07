package com.example.qa.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Question Entity
 * 
 * JPA entity representing a question in the system.
 * Maps to the "questions" table in the database.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - topic: Question category/topic (e.g., Technology, Science)
 * - title: Question title
 * - description: Detailed question description
 * - status: Question status (PENDING, APPROVED, REJECTED)
 * - postedBy: Username of the user who posted the question
 * - postedAt: Timestamp when question was posted
 * - updatedAt: Timestamp when question was last updated
 * - approvedBy: Username of admin who approved (if approved)
 * - rejectedBy: Username of admin who rejected (if rejected)
 * - closed: Whether question thread is closed
 * - resolved: Whether question has been resolved
 * 
 * @author DoConnect Team
 */
@Entity
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@Table(name = "questions") // Maps to "questions" table in database
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topic;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(nullable = false)
    private String postedBy;

    private LocalDateTime postedAt = LocalDateTime.now();

    private LocalDateTime updatedAt;

    private String approvedBy;
    private String rejectedBy;

    private boolean closed = false;
    private boolean resolved = false;
}
