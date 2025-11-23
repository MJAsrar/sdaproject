package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "MenuItems", schema = "dbo")
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer itemID;
    
    @Column(nullable = false)
    public Integer cafeID;
    
    @Column(nullable = false, length = 100)
    public String name;
    
    @Column(length = 500)
    public String description;
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal price;
    
    @Column(nullable = false, length = 50)
    public String category;
    
    @Column(length = 500)
    public String imageURL;
    
    @Column(nullable = false)
    public Boolean isAvailable = true;
    
    @Column(nullable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
}

