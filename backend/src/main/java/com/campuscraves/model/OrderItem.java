package com.campuscraves.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "OrderItems")
public class OrderItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer lineItemID; // Database column name
    
    @Column(nullable = false)
    public Integer orderID;
    
    @Column(nullable = false)
    public Integer itemID;
    
    @Column(nullable = false)
    public Integer quantity;
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal itemPrice; // Database column name
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal subTotal;

    public OrderItem() {}

    public OrderItem(Integer lineItemID, Integer orderID, Integer itemID, Integer quantity,
                    BigDecimal itemPrice, BigDecimal subTotal) {
        this.lineItemID = lineItemID;
        this.orderID = orderID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
        this.subTotal = subTotal;
    }
}

