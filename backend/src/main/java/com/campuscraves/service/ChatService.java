package com.campuscraves.service;

import com.campuscraves.dto.ChatMessageDTO;
import com.campuscraves.dto.SendMessageRequest;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    @Autowired
    private ChatSessionRepository chatSessionRepository;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CafeRepository cafeRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    // Get or create chat session for an order
    @Transactional
    public ChatSession getOrCreateSession(Integer orderID, Integer studentID, Integer cafeID, Integer agentID) {
        // Try to find existing session
        ChatSession existingSession = chatSessionRepository.findByOrderID(orderID).orElse(null);
        if (existingSession != null) {
            return existingSession;
        }

        // Create new session
        ChatSession session = new ChatSession();
        session.orderID = orderID;
        session.studentID = studentID;
        session.cafeID = cafeID;
        session.agentID = agentID;
        session.startTime = LocalDateTime.now();

        return chatSessionRepository.save(session);
    }

    // Send a message
    @Transactional
    public ChatMessageDTO sendMessage(Integer sessionID, SendMessageRequest request) {
        // Verify session exists
        ChatSession session = chatSessionRepository.findById(sessionID)
                .orElseThrow(() -> new RuntimeException("Chat session not found"));

        // Create message
        ChatMessage message = new ChatMessage();
        message.sessionID = sessionID;
        message.sentBy = request.senderID;
        message.sentByRole = request.senderType;
        message.messageText = request.messageText;
        message.timestamp = LocalDateTime.now();

        message = chatMessageRepository.save(message);
        return convertToDTO(message);
    }

    // Get messages for a session
    public List<ChatMessageDTO> getSessionMessages(Integer sessionID) {
        List<ChatMessage> messages = chatMessageRepository.findBySessionIDOrderByTimestampAsc(sessionID);
        return messages.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Get chat sessions for a user
    public List<ChatSession> getUserSessions(Integer userID, String userType) {
        switch (userType.toLowerCase()) {
            case "student":
                return chatSessionRepository.findByStudentID(userID);
            case "cafe":
                return chatSessionRepository.findByCafeID(userID);
            case "agent":
            case "deliveryagent":
                return chatSessionRepository.findByAgentID(userID);
            default:
                throw new RuntimeException("Invalid user type");
        }
    }

    // Convert message to DTO
    private ChatMessageDTO convertToDTO(ChatMessage message) {
        ChatMessageDTO dto = new ChatMessageDTO();
        dto.messageID = message.msgID;
        dto.sessionID = message.sessionID;
        dto.senderID = message.sentBy;
        dto.senderType = message.sentByRole;
        dto.messageText = message.messageText;
        dto.sentAt = message.timestamp;

        // Get sender name based on type
        switch (message.sentByRole.toLowerCase()) {
            case "student":
                studentRepository.findById(message.sentBy)
                        .ifPresent(s -> dto.senderName = s.name);
                break;
            case "cafe":
                cafeRepository.findById(message.sentBy)
                        .ifPresent(c -> dto.senderName = c.name);
                break;
            case "deliveryagent":
            case "agent":
                deliveryAgentRepository.findById(message.sentBy)
                        .ifPresent(d -> dto.senderName = d.name);
                break;
        }

        return dto;
    }
}

