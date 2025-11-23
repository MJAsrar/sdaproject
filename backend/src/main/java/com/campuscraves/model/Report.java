package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reportID;
    
    @Column(nullable = false)
    private Integer adminID;
    
    private Integer cafeID;
    
    @Column(nullable = false)
    private LocalDateTime generatedDate = LocalDateTime.now();
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    @Column(nullable = false, length = 50)
    private String reportType;
    
    @Column(length = 500)
    private String filterCriteria;
    
    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String reportData;
}

