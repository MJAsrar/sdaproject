package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "DeliveryHistory")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer recordID;
    
    @Column(nullable = false)
    private Integer agentID;
    
    @Column(nullable = false)
    private Integer orderID;
    
    @Column(nullable = false)
    private LocalDate deliveryDate;
    
    @Column(nullable = false)
    private LocalTime deliveryTime;
    
    @Column(nullable = false, length = 20)
    private String status;
}

