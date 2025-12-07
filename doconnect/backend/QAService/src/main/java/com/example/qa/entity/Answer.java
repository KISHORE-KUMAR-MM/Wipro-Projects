package com.example.qa.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Answer Entity
 * 
 * JPA entity representing an answer to a question.
 * Maps to the "answers" table in the database.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - questionId: ID of the question this answer belongs to
 * - answerText: The answer content
 * - answeredBy: Username of the user who posted the answer
 * - status: Answer status (PENDING, APPROVED, REJECTED)
 * - approvedBy: Username of admin who approved (if approved)
 * - rejectedBy: Username of admin who rejected (if rejected)
 * - createdAt: Timestamp when answer was created
 * 
 * Workflow:
 * - New answers start with status PENDING
 * - Admin must approve before answer is visible to users
 * 
 * @author DoConnect Team
 */
@Entity
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@Table(name = "answers") // Maps to "answers" table in database
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long questionId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String answerText;

    @Column(nullable = false)
    private String answeredBy;

    @Column(nullable = false)
    private String status = "PENDING";

    private String approvedBy;
    private String rejectedBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}
