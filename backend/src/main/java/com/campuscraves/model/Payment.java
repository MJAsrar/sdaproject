package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer paymentID;
    
    @Column(nullable = false, unique = true)
    private Integer orderID;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    
    @Column(nullable = false)
    private LocalDateTime paymentDate = LocalDateTime.now();
    
    @Column(nullable = false, length = 50)
    private String paymentMethod; // Cash, Card, Online
    
    @Column(nullable = false, length = 20)
    private String paymentStatus = "Pending"; // Pending, Success, Failed, Refunded
    
    @Column(length = 100)
    private String transactionID;
}

