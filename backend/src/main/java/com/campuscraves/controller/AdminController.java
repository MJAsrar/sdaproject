package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Get system statistics
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSystemStats() {
        try {
            Map<String, Object> stats = adminService.getSystemStats();
            return ResponseEntity.ok(ApiResponse.success(stats, "System statistics retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get all users
    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserManagementDTO>>> getAllUsers(
            @RequestParam(required = false) String userType) {
        try {
            List<UserManagementDTO> users = adminService.getAllUsers(userType);
            return ResponseEntity.ok(ApiResponse.success(users, "Users retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Toggle user active status
    @PatchMapping("/users/{userType}/{userId}/toggle-status")
    public ResponseEntity<ApiResponse<UserManagementDTO>> toggleUserStatus(
            @PathVariable String userType,
            @PathVariable Integer userId) {
        try {
            UserManagementDTO user = adminService.toggleUserStatus(userType, userId);
            return ResponseEntity.ok(ApiResponse.success(user, "User status updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get sales report
    @GetMapping("/reports/sales")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSalesReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(required = false) Integer cafeId) {
        try {
            Map<String, Object> report = adminService.getSalesReport(startDate, endDate, cafeId);
            return ResponseEntity.ok(ApiResponse.success(report, "Sales report generated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get all orders (admin view)
    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getAllOrders(
            @RequestParam(required = false) String status) {
        try {
            List<OrderDTO> orders = adminService.getAllOrders(status);
            return ResponseEntity.ok(ApiResponse.success(orders, "Orders retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

