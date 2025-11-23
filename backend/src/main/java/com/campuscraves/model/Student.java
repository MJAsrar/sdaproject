package com.campuscraves.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Students")
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer studentID;
    
    @Column(nullable = false, length = 100)
    public String name;
    
    @Column(nullable = false, unique = true, length = 100)
    public String email;
    
    @Column(nullable = false, length = 255)
    public String password;
    
    @Column(length = 15)
    public String phoneNumber;
    
    @Column(length = 10)
    public String tableNumber;
    
    @Column(nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(nullable = false)
    public Boolean isActive = true;

    public Student() {}

    public Student(Integer studentID, String name, String email, String password, 
                  String phoneNumber, String tableNumber, LocalDateTime createdAt, Boolean isActive) {
        this.studentID = studentID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.tableNumber = tableNumber;
        this.createdAt = createdAt;
        this.isActive = isActive;
    }
}

