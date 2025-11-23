package com.campuscraves.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {
    
    @GetMapping("/health")
    public String healthCheck() {
        return "Server is running! ✅";
    }
}

