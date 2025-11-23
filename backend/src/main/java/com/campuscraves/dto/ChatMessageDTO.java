package com.campuscraves.dto;

import java.time.LocalDateTime;

public class ChatMessageDTO {
    public Integer messageID;
    public Integer sessionID;
    public Integer senderID;
    public String senderType; // Student, Cafe, DeliveryAgent
    public String senderName;
    public String messageText;
    public LocalDateTime sentAt;

    public ChatMessageDTO() {}

    public ChatMessageDTO(Integer messageID, Integer sessionID, Integer senderID, 
                         String senderType, String senderName, String messageText, 
                         LocalDateTime sentAt) {
        this.messageID = messageID;
        this.sessionID = sessionID;
        this.senderID = senderID;
        this.senderType = senderType;
        this.senderName = senderName;
        this.messageText = messageText;
        this.sentAt = sentAt;
    }
}

