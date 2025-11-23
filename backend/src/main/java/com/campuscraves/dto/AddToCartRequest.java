package com.campuscraves.dto;

public class AddToCartRequest {
    public Integer itemID;
    public Integer quantity;

    public AddToCartRequest() {}

    public AddToCartRequest(Integer itemID, Integer quantity) {
        this.itemID = itemID;
        this.quantity = quantity;
    }
}

