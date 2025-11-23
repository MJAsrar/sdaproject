package com.campuscraves.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Carts")
public class Cart {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer cartID;
    
    @Column(nullable = false, unique = true)
    public Integer studentID;
    
    @Column(precision = 10, scale = 2)
    public BigDecimal totalAmount = BigDecimal.ZERO;
    
    @Column(nullable = false)
    public LocalDateTime lastUpdated = LocalDateTime.now();

    public Cart() {}

    public Cart(Integer cartID, Integer studentID, BigDecimal totalAmount, LocalDateTime lastUpdated) {
        this.cartID = cartID;
        this.studentID = studentID;
        this.totalAmount = totalAmount;
        this.lastUpdated = lastUpdated;
    }
}

