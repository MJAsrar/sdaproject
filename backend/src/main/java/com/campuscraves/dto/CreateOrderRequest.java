package com.campuscraves.dto;

public class CreateOrderRequest {
    public Integer cafeID;
    public String orderType; // Pickup or Delivery
    public String tableNumber; // For Pickup
    public String pickupPoint; // For Pickup
    public String specialInstructions;

    public CreateOrderRequest() {}

    public CreateOrderRequest(Integer cafeID, String orderType, String tableNumber, 
                             String pickupPoint, String specialInstructions) {
        this.cafeID = cafeID;
        this.orderType = orderType;
        this.tableNumber = tableNumber;
        this.pickupPoint = pickupPoint;
        this.specialInstructions = specialInstructions;
    }
}

