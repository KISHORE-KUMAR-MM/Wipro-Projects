package com.example.chat.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Chat Message Entity
 * 
 * JPA entity representing a chat message in the system.
 * Maps to the "chat_messages" table in the database.
 * 
 * Fields:
 * - id: Primary key, auto-generated
 * - username: Username of the message sender
 * - message: The chat message content
 * - timestamp: When the message was sent
 * - sessionId: Session identifier for grouping messages
 * 
 * @author DoConnect Team
 */
@Entity
@Data // Lombok: Generates getters, setters, toString, equals, hashCode
@Table(name = "chat_messages") // Maps to "chat_messages" table in database
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    @Column(nullable = false)
    private String sessionId;
}

