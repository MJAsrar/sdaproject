package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Admins")
public class Admin {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer adminID;
    
    @Column(nullable = false, length = 100)
    public String name;
    
    @Column(nullable = false, unique = true, length = 100)
    public String email;
    
    @Column(nullable = false, length = 255)
    public String password;
    
    @Column(nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();

    public Admin() {}

    public Admin(Integer adminID, String name, String email, String password, LocalDateTime createdAt) {
        this.adminID = adminID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.createdAt = createdAt;
    }
}

