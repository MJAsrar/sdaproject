package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ChatMessages")
public class ChatMessage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer msgID;
    
    @Column(nullable = false)
    public Integer sessionID;
    
    @Column(nullable = false, length = 1000)
    public String messageText;
    
    @Column(nullable = false)
    public LocalDateTime timestamp = LocalDateTime.now();
    
    @Column(nullable = false)
    public Integer sentBy; // User ID
    
    @Column(nullable = false, length = 20)
    public String sentByRole; // STUDENT, CAFE, AGENT
    
    @Column(nullable = false)
    public Boolean isRead = false;
    
    @Column(nullable = false)
    public Boolean isDelivered = true;

    public ChatMessage() {}

    public ChatMessage(Integer msgID, Integer sessionID, String messageText, LocalDateTime timestamp,
                      Integer sentBy, String sentByRole, Boolean isRead, Boolean isDelivered) {
        this.msgID = msgID;
        this.sessionID = sessionID;
        this.messageText = messageText;
        this.timestamp = timestamp;
        this.sentBy = sentBy;
        this.sentByRole = sentByRole;
        this.isRead = isRead;
        this.isDelivered = isDelivered;
    }
}

