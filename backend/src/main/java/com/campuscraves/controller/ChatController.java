package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.model.ChatSession;
import com.campuscraves.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    // Get or create chat session for an order
    @PostMapping("/session")
    public ResponseEntity<ApiResponse<ChatSession>> getOrCreateSession(
            @RequestParam Integer orderID,
            @RequestParam Integer studentID,
            @RequestParam Integer cafeID,
            @RequestParam(required = false) Integer agentID) {
        try {
            ChatSession session = chatService.getOrCreateSession(orderID, studentID, cafeID, agentID);
            return ResponseEntity.ok(ApiResponse.success(session, "Chat session retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Send a message
    @PostMapping("/session/{sessionId}/message")
    public ResponseEntity<ApiResponse<ChatMessageDTO>> sendMessage(
            @PathVariable Integer sessionId,
            @RequestBody SendMessageRequest request) {
        try {
            ChatMessageDTO message = chatService.sendMessage(sessionId, request);
            return ResponseEntity.ok(ApiResponse.success(message, "Message sent"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get messages for a session
    @GetMapping("/session/{sessionId}/messages")
    public ResponseEntity<ApiResponse<List<ChatMessageDTO>>> getSessionMessages(
            @PathVariable Integer sessionId) {
        try {
            List<ChatMessageDTO> messages = chatService.getSessionMessages(sessionId);
            return ResponseEntity.ok(ApiResponse.success(messages, "Messages retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get user's chat sessions
    @GetMapping("/user/{userId}/sessions")
    public ResponseEntity<ApiResponse<List<ChatSession>>> getUserSessions(
            @PathVariable Integer userId,
            @RequestParam String userType) {
        try {
            List<ChatSession> sessions = chatService.getUserSessions(userId, userType);
            return ResponseEntity.ok(ApiResponse.success(sessions, "Sessions retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

