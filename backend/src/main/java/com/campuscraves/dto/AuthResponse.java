package com.campuscraves.dto;

public class AuthResponse {
    public Integer userId;
    public String name;
    public String email;
    public String role;
    public String token; // Simple token for now

    public AuthResponse() {}

    public AuthResponse(Integer userId, String name, String email, String role, String token) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.token = token;
    }
}

