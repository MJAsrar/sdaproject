package com.campuscraves.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartDTO {
    public Integer cartID;
    public Integer studentID;
    public BigDecimal totalAmount;
    public List<CartItemDTO> items;

    public CartDTO() {}

    public CartDTO(Integer cartID, Integer studentID, BigDecimal totalAmount, List<CartItemDTO> items) {
        this.cartID = cartID;
        this.studentID = studentID;
        this.totalAmount = totalAmount;
        this.items = items;
    }
}

