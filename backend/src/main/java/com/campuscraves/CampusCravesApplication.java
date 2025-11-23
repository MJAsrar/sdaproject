package com.campuscraves;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusCravesApplication {

    public static void main(String[] args) {
        SpringApplication.run(CampusCravesApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("✓ CampusCraves Backend Started!");
        System.out.println("Server running on: http://localhost:8080");
        System.out.println("========================================\n");
    }
}

