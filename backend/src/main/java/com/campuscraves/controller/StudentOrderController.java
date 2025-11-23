package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.service.StudentOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class StudentOrderController {

    @Autowired
    private StudentOrderService studentOrderService;

    // Place order from cart
    @PostMapping("/student/{studentId}/place")
    public ResponseEntity<ApiResponse<OrderDTO>> placeOrder(
            @PathVariable Integer studentId,
            @RequestBody CreateOrderRequest request) {
        try {
            OrderDTO order = studentOrderService.placeOrder(studentId, request);
            return ResponseEntity.ok(ApiResponse.success(order, "Order placed successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get student's orders
    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getStudentOrders(
            @PathVariable Integer studentId) {
        try {
            List<OrderDTO> orders = studentOrderService.getStudentOrders(studentId);
            return ResponseEntity.ok(ApiResponse.success(orders, "Orders retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

