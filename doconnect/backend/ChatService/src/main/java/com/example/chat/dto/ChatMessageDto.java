package com.example.chat.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * Chat Message Data Transfer Object
 * 
 * DTO for transferring chat message data in API responses.
 * Used to expose chat message information without exposing internal entity details.
 * 
 * Fields:
 * - id: Message unique identifier
 * - username: Username of the message sender
 * - message: The chat message content
 * - timestamp: When the message was sent
 * - sessionId: Session identifier for grouping messages
 * 
 * @author DoConnect Team
 */
@Data
public class ChatMessageDto {
    /** Message unique identifier */
    private Long id;
    
    /** Username of the message sender */
    private String username;
    
    /** The chat message content */
    private String message;
    
    /** When the message was sent */
    private LocalDateTime timestamp;
    
    /** Session identifier for grouping messages */
    private String sessionId;
}

