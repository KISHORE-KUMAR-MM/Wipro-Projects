package com.example.chat.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.chat.entity.ChatMessage;

/**
 * Chat Message Repository Interface
 * 
 * Spring Data JPA repository for ChatMessage entity operations.
 * Extends JpaRepository to provide CRUD operations and custom query methods.
 * 
 * Methods:
 * - findBySessionIdOrderByTimestampAsc: Get messages for a session, ordered by timestamp
 * - findByUsernameOrderByTimestampAsc: Get messages by username, ordered by timestamp
 * 
 * @author DoConnect Team
 */
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    /**
     * Finds all chat messages for a given session ID, ordered by timestamp ascending
     * 
     * @param sessionId Session identifier
     * @return List of chat messages ordered by timestamp
     */
    List<ChatMessage> findBySessionIdOrderByTimestampAsc(String sessionId);
    
    /**
     * Finds all chat messages by a specific username, ordered by timestamp ascending
     * 
     * @param username Username to search for
     * @return List of chat messages ordered by timestamp
     */
    List<ChatMessage> findByUsernameOrderByTimestampAsc(String username);
}

