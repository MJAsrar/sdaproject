package com.campuscraves.dto;

import java.time.LocalDateTime;

public class UserManagementDTO {
    public Integer userID;
    public String userType; // Student, Cafe, DeliveryAgent
    public String name;
    public String email;
    public String phoneNumber;
    public Boolean isActive;
    public LocalDateTime createdAt;

    public UserManagementDTO() {}

    public UserManagementDTO(Integer userID, String userType, String name, String email,
                            String phoneNumber, Boolean isActive, LocalDateTime createdAt) {
        this.userID = userID;
        this.userType = userType;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }
}

