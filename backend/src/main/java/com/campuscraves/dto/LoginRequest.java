package com.campuscraves.dto;

public class LoginRequest {
    public String email;
    public String password;
    public String role; // student, cafe, deliveryagent, admin

    public LoginRequest() {}

    public LoginRequest(String email, String password, String role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }
}

