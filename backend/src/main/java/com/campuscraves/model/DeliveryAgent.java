package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "DeliveryAgents")
public class DeliveryAgent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer agentID;
    
    @Column(nullable = false, length = 100)
    public String name;
    
    @Column(nullable = false, unique = true, length = 100)
    public String email;
    
    @Column(nullable = false, length = 255)
    public String password;
    
    @Column(length = 15)
    public String phoneNumber;
    
    @Column(nullable = false)
    public Boolean isAvailable = true;
    
    @Column(nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(nullable = false)
    public Boolean isActive = true;

    public DeliveryAgent() {}

    public DeliveryAgent(Integer agentID, String name, String email, String password, 
                        String phoneNumber, Boolean isAvailable, LocalDateTime createdAt, Boolean isActive) {
        this.agentID = agentID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.isAvailable = isAvailable;
        this.createdAt = createdAt;
        this.isActive = isActive;
    }
}

