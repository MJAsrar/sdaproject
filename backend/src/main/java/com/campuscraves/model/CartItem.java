package com.campuscraves.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "CartItems")
public class CartItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer cartItemID;
    
    @Column(nullable = false)
    public Integer cartID;
    
    @Column(nullable = false)
    public Integer itemID;
    
    @Column(nullable = false)
    public Integer quantity = 1;
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal itemPrice;
    
    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal subTotal;
    
    @Column(nullable = false)
    public LocalDateTime addedAt = LocalDateTime.now();

    public CartItem() {}

    public CartItem(Integer cartItemID, Integer cartID, Integer itemID, Integer quantity,
                   BigDecimal itemPrice, BigDecimal subTotal, LocalDateTime addedAt) {
        this.cartItemID = cartItemID;
        this.cartID = cartID;
        this.itemID = itemID;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
        this.subTotal = subTotal;
        this.addedAt = addedAt;
    }
}

