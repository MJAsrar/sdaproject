package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Cafes")
public class Cafe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer cafeID;
    
    @Column(nullable = false, length = 100)
    public String name;
    
    @Column(nullable = false, unique = true, length = 100)
    public String email;
    
    @Column(nullable = false, length = 255)
    public String password;
    
    @Column(length = 15)
    public String phoneNumber;
    
    @Column(length = 500)
    public String description;
    
    @Column(length = 200)
    public String location;
    
    @Column(nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(nullable = false)
    public Boolean isActive = true;

    public Cafe() {}

    public Cafe(Integer cafeID, String name, String email, String password, String phoneNumber,
                String description, String location, LocalDateTime createdAt, Boolean isActive) {
        this.cafeID = cafeID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.description = description;
        this.location = location;
        this.createdAt = createdAt;
        this.isActive = isActive;
    }
}

