package com.campuscraves.dto;

public class SignupRequest {
    public String name;
    public String email;
    public String password;
    public String phoneNumber;
    public String role; // student, cafe, deliveryagent
    
    // Cafe-specific fields
    public String location;
    public String description;

    public SignupRequest() {}
}

