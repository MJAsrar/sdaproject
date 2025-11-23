package com.campuscraves.dto;

import java.math.BigDecimal;

public class MenuItemRequest {
    public String name;
    public String description;
    public BigDecimal price;
    public String category;
    public String imageURL;
    public Boolean isAvailable;

    public MenuItemRequest() {}

    public MenuItemRequest(String name, String description, BigDecimal price, 
                          String category, String imageURL, Boolean isAvailable) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageURL = imageURL;
        this.isAvailable = isAvailable;
    }
}

