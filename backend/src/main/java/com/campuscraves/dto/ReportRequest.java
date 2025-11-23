package com.campuscraves.dto;

import java.time.LocalDateTime;

public class ReportRequest {
    public String reportType; // Sales, Orders, Deliveries, Users
    public LocalDateTime startDate;
    public LocalDateTime endDate;
    public Integer cafeID; // Optional, for cafe-specific reports

    public ReportRequest() {}

    public ReportRequest(String reportType, LocalDateTime startDate, LocalDateTime endDate, Integer cafeID) {
        this.reportType = reportType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.cafeID = cafeID;
    }
}

