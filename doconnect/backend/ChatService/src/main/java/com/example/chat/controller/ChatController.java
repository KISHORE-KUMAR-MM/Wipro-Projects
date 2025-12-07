package com.example.chat.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.chat.dto.ChatMessageDto;
import com.example.chat.service.ChatService;

/**
 * Chat REST Controller
 * 
 * REST controller for chat message history and retrieval operations.
 * Provides endpoints for accessing chat history via HTTP (WebSocket is handled separately).
 * 
 * Endpoints:
 * - GET /api/chat/history/{sessionId} - Get chat history for a session
 * - GET /api/chat/user/{username} - Get all messages by a specific user
 * 
 * @author DoConnect Team
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/history/{sessionId}")
    public List<ChatMessageDto> getChatHistory(@PathVariable String sessionId) {
        return chatService.getChatHistory(sessionId);
    }

    @GetMapping("/user/{username}")
    public List<ChatMessageDto> getMessagesByUser(@PathVariable String username) {
        return chatService.getMessagesByUser(username);
    }
}

