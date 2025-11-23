package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "SalesHistory")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer recordID;
    
    @Column(nullable = false)
    private Integer orderID;
    
    @Column(nullable = false)
    private Integer cafeID;
    
    @Column(nullable = false)
    private LocalDateTime saleDate;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal saleRevenue;
}

