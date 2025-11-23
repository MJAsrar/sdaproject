package com.campuscraves.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {
    public Integer orderID;
    public Integer studentID;
    public String studentName;
    public Integer cafeID;
    public String cafeName;
    public Integer deliveryAgentID;
    public String deliveryAgentName;
    public BigDecimal totalAmount;
    public String status;
    public String deliveryAddress;
    public String specialInstructions;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
    public List<OrderItemDTO> items;

    public OrderDTO() {}

    public OrderDTO(Integer orderID, Integer studentID, String studentName, Integer cafeID, 
                   String cafeName, Integer deliveryAgentID, String deliveryAgentName,
                   BigDecimal totalAmount, String status, String deliveryAddress, 
                   String specialInstructions, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.orderID = orderID;
        this.studentID = studentID;
        this.studentName = studentName;
        this.cafeID = cafeID;
        this.cafeName = cafeName;
        this.deliveryAgentID = deliveryAgentID;
        this.deliveryAgentName = deliveryAgentName;
        this.totalAmount = totalAmount;
        this.status = status;
        this.deliveryAddress = deliveryAddress;
        this.specialInstructions = specialInstructions;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}

