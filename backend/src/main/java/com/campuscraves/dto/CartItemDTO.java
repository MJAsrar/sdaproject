package com.campuscraves.dto;

import java.math.BigDecimal;

public class CartItemDTO {
    public Integer cartItemID;
    public Integer itemID;
    public String itemName;
    public BigDecimal itemPrice;
    public Integer quantity;
    public BigDecimal subTotal;
    public String imageURL;

    public CartItemDTO() {}

    public CartItemDTO(Integer cartItemID, Integer itemID, String itemName, 
                      BigDecimal itemPrice, Integer quantity, BigDecimal subTotal, String imageURL) {
        this.cartItemID = cartItemID;
        this.itemID = itemID;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.subTotal = subTotal;
        this.imageURL = imageURL;
    }
}

