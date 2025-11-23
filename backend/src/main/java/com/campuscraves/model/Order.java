package com.campuscraves.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer orderID;
    
    @Column(nullable = false)
    public Integer studentID;
    
    @Column(nullable = false)
    public Integer cafeID;
    
    public Integer agentID; // Database column name
    
    @Column(nullable = false)
    public LocalDateTime orderDate = LocalDateTime.now(); // Database column name
    
    @Column(nullable = false, length = 20)
    public String orderType; // Pickup or Delivery
    
    @Column(nullable = false, length = 30)
    public String status = "Placed"; // Placed, Preparing, Ready, Dispatched, Delivered, Cancelled
    
    @Column(length = 10)
    public String tableNumber;
    
    @Column(length = 100)
    public String pickupPoint; // Database column name
    
    public LocalDateTime deliveryDeadline;
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal totalAmount;
    
    @Column(length = 500)
    public String specialInstructions;

    public Order() {}

    public Order(Integer orderID, Integer studentID, Integer cafeID, Integer agentID, 
                 LocalDateTime orderDate, String orderType, String status,
                 String tableNumber, String pickupPoint, LocalDateTime deliveryDeadline,
                 BigDecimal totalAmount, String specialInstructions) {
        this.orderID = orderID;
        this.studentID = studentID;
        this.cafeID = cafeID;
        this.agentID = agentID;
        this.orderDate = orderDate;
        this.orderType = orderType;
        this.status = status;
        this.tableNumber = tableNumber;
        this.pickupPoint = pickupPoint;
        this.deliveryDeadline = deliveryDeadline;
        this.totalAmount = totalAmount;
        this.specialInstructions = specialInstructions;
    }
}

