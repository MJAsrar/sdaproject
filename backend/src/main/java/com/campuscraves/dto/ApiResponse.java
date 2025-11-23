package com.campuscraves.dto;

public class ApiResponse<T> {
    public T data;
    public boolean success;
    public String message;

    public ApiResponse() {}

    public ApiResponse(T data, boolean success, String message) {
        this.data = data;
        this.success = success;
        this.message = message;
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(data, true, message);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(null, false, message);
    }
}

