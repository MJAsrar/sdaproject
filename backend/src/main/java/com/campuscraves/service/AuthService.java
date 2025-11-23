package com.campuscraves.service;

import com.campuscraves.dto.AuthResponse;
import com.campuscraves.dto.LoginRequest;
import com.campuscraves.dto.SignupRequest;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Base64;

@Service
public class AuthService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CafeRepository cafeRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    @Autowired
    private AdminRepository adminRepository;

    // Login
    public AuthResponse login(LoginRequest request) {
        String role = request.role.toLowerCase();

        switch (role) {
            case "student":
                Student student = studentRepository.findByEmail(request.email)
                        .orElseThrow(() -> new RuntimeException("Invalid email or password"));
                if (!student.password.equals(request.password)) {
                    throw new RuntimeException("Invalid email or password");
                }
                if (!student.isActive) {
                    throw new RuntimeException("Account is inactive. Please contact admin.");
                }
                return new AuthResponse(student.studentID, student.name, student.email, "student", 
                        generateToken(student.studentID, "student"));

            case "cafe":
                Cafe cafe = cafeRepository.findByEmail(request.email)
                        .orElseThrow(() -> new RuntimeException("Invalid email or password"));
                if (!cafe.password.equals(request.password)) {
                    throw new RuntimeException("Invalid email or password");
                }
                if (!cafe.isActive) {
                    throw new RuntimeException("Account is inactive. Please contact admin.");
                }
                return new AuthResponse(cafe.cafeID, cafe.name, cafe.email, "cafe", 
                        generateToken(cafe.cafeID, "cafe"));

            case "deliveryagent":
                DeliveryAgent agent = deliveryAgentRepository.findByEmail(request.email)
                        .orElseThrow(() -> new RuntimeException("Invalid email or password"));
                if (!agent.password.equals(request.password)) {
                    throw new RuntimeException("Invalid email or password");
                }
                if (!agent.isActive) {
                    throw new RuntimeException("Account is inactive. Please contact admin.");
                }
                return new AuthResponse(agent.agentID, agent.name, agent.email, "deliveryagent", 
                        generateToken(agent.agentID, "deliveryagent"));

            case "admin":
                Admin admin = adminRepository.findByEmail(request.email)
                        .orElseThrow(() -> new RuntimeException("Invalid email or password"));
                if (!admin.password.equals(request.password)) {
                    throw new RuntimeException("Invalid email or password");
                }
                return new AuthResponse(admin.adminID, admin.name, admin.email, "admin", 
                        generateToken(admin.adminID, "admin"));

            default:
                throw new RuntimeException("Invalid role");
        }
    }

    // Signup
    @Transactional
    public AuthResponse signup(SignupRequest request) {
        String role = request.role.toLowerCase();

        switch (role) {
            case "student":
                // Check if email already exists
                if (studentRepository.findByEmail(request.email).isPresent()) {
                    throw new RuntimeException("Email already registered");
                }

                Student student = new Student();
                student.name = request.name;
                student.email = request.email;
                student.password = request.password; // In production, use BCrypt
                student.phoneNumber = request.phoneNumber;
                student.isActive = true;
                student.createdAt = LocalDateTime.now();
                student = studentRepository.save(student);

                return new AuthResponse(student.studentID, student.name, student.email, "student", 
                        generateToken(student.studentID, "student"));

            case "cafe":
                if (cafeRepository.findByEmail(request.email).isPresent()) {
                    throw new RuntimeException("Email already registered");
                }

                Cafe cafe = new Cafe();
                cafe.name = request.name;
                cafe.email = request.email;
                cafe.password = request.password;
                cafe.phoneNumber = request.phoneNumber;
                cafe.location = request.location;
                cafe.description = request.description;
                cafe.isActive = true;
                cafe.createdAt = LocalDateTime.now();
                cafe = cafeRepository.save(cafe);

                return new AuthResponse(cafe.cafeID, cafe.name, cafe.email, "cafe", 
                        generateToken(cafe.cafeID, "cafe"));

            case "deliveryagent":
                if (deliveryAgentRepository.findByEmail(request.email).isPresent()) {
                    throw new RuntimeException("Email already registered");
                }

                DeliveryAgent agent = new DeliveryAgent();
                agent.name = request.name;
                agent.email = request.email;
                agent.password = request.password;
                agent.phoneNumber = request.phoneNumber;
                agent.isActive = true;
                agent.isAvailable = true;
                agent.createdAt = LocalDateTime.now();
                agent = deliveryAgentRepository.save(agent);

                return new AuthResponse(agent.agentID, agent.name, agent.email, "deliveryagent", 
                        generateToken(agent.agentID, "deliveryagent"));

            default:
                throw new RuntimeException("Invalid role. Students, Cafes, and Delivery Agents can sign up.");
        }
    }

    // Simple token generation (in production, use JWT)
    private String generateToken(Integer userId, String role) {
        String tokenData = userId + ":" + role + ":" + System.currentTimeMillis();
        return Base64.getEncoder().encodeToString(tokenData.getBytes());
    }
}

