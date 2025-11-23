package com.campuscraves.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer notificationID;
    
    @Column(nullable = false)
    private Integer studentID;
    
    @Column(nullable = false, length = 500)
    private String message;
    
    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();
    
    @Column(nullable = false, length = 50)
    private String notificationType; // ORDER_PLACED, ORDER_READY, ORDER_DELIVERED, etc.
    
    @Column(nullable = false)
    private Boolean isRead = false;
    
    private Integer relatedOrderID;
}

