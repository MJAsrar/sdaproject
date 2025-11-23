package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "OrderHistory")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer recordID;
    
    @Column(nullable = false)
    private Integer orderID;
    
    @Column(nullable = false)
    private Integer studentID;
    
    @Column(nullable = false)
    private LocalDateTime viewedDate = LocalDateTime.now();
}

