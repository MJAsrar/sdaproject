package com.campuscraves.dto;

public class UpdateOrderStatusRequest {
    public String status;
    public String notes;

    public UpdateOrderStatusRequest() {}

    public UpdateOrderStatusRequest(String status, String notes) {
        this.status = status;
        this.notes = notes;
    }
}

