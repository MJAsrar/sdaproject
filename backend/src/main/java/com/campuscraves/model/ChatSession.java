package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ChatSessions")
public class ChatSession {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer sessionID;
    
    @Column(nullable = false)
    public Integer studentID;
    
    public Integer cafeID;
    
    public Integer agentID;
    
    public Integer orderID;
    
    @Column(nullable = false)
    public LocalDateTime startTime = LocalDateTime.now();
    
    public LocalDateTime endTime;
    
    @Column(length = 20)
    public String status = "Active"; // Active, Closed

    public ChatSession() {}

    public ChatSession(Integer sessionID, Integer studentID, Integer cafeID, Integer agentID,
                      Integer orderID, LocalDateTime startTime, LocalDateTime endTime, String status) {
        this.sessionID = sessionID;
        this.studentID = studentID;
        this.cafeID = cafeID;
        this.agentID = agentID;
        this.orderID = orderID;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }
}

