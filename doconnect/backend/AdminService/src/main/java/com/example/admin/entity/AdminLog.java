package com.example.admin.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Admin Log Entity
 * 
 * JPA entity representing an admin action log entry.
 * Maps to the "admin_logs" table in the database.
 * Used for audit trail and compliance tracking.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - adminUsername: Username of the admin who performed the action
 * - action: Type of action performed (e.g., APPROVE_QUESTION, DELETE_ANSWER)
 * - targetType: Type of resource affected (QUESTION, ANSWER, USER)
 * - targetId: ID of the resource that was affected
 * - description: Optional description of the action
 * - timestamp: When the action was performed
 * 
 * @author DoConnect Team
 */
@Entity
@Table(name = "admin_logs") // Maps to "admin_logs" table in database
@Getter // Lombok: Generates getters
@Setter // Lombok: Generates setters
@NoArgsConstructor // Lombok: Generates no-args constructor
@AllArgsConstructor // Lombok: Generates all-args constructor
@Builder // Lombok: Generates builder pattern
public class AdminLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "admin_username")
    private String adminUsername;       
    
    private String action;       
    
    @Column(name = "target_type")
    private String targetType;    
    
    @Column(name = "target_id")
    private Long targetId;         
    
    private String description;      
  
    @Column(nullable = false)
    private String timestamp;           
}