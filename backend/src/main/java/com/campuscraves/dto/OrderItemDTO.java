package com.campuscraves.dto;

import java.math.BigDecimal;

public class OrderItemDTO {
    public Integer orderItemID;
    public Integer itemID;
    public String itemName;
    public Integer quantity;
    public BigDecimal priceAtOrder;
    public String specialRequests;

    public OrderItemDTO() {}

    public OrderItemDTO(Integer orderItemID, Integer itemID, String itemName, 
                       Integer quantity, BigDecimal priceAtOrder, String specialRequests) {
        this.orderItemID = orderItemID;
        this.itemID = itemID;
        this.itemName = itemName;
        this.quantity = quantity;
        this.priceAtOrder = priceAtOrder;
        this.specialRequests = specialRequests;
    }
}

