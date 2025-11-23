package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.model.MenuItem;
import com.campuscraves.service.OrderService;
import com.campuscraves.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant")
@CrossOrigin(origins = "*")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private OrderService orderService;

    // ========== Order Management ==========

    @GetMapping("/{cafeId}/orders")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getCafeOrders(
            @PathVariable Integer cafeId,
            @RequestParam(required = false) String status) {
        try {
            List<OrderDTO> orders = orderService.getOrdersByCafe(cafeId, status);
            return ResponseEntity.ok(ApiResponse.success(orders, "Orders retrieved successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/{cafeId}/orders/{orderId}")
    public ResponseEntity<ApiResponse<OrderDTO>> getOrderDetails(
            @PathVariable Integer cafeId,
            @PathVariable Integer orderId) {
        try {
            OrderDTO order = orderService.getOrderDetails(orderId);
            // Verify order belongs to this cafe
            if (!order.cafeID.equals(cafeId)) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Order does not belong to this cafe"));
            }
            return ResponseEntity.ok(ApiResponse.success(order, "Order details retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{cafeId}/orders/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderDTO>> updateOrderStatus(
            @PathVariable Integer cafeId,
            @PathVariable Integer orderId,
            @RequestBody UpdateOrderStatusRequest request) {
        try {
            // Verify order belongs to this cafe first
            OrderDTO existingOrder = orderService.getOrderDetails(orderId);
            if (!existingOrder.cafeID.equals(cafeId)) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Order does not belong to this cafe"));
            }

            OrderDTO updated = orderService.updateOrderStatus(orderId, request);
            return ResponseEntity.ok(ApiResponse.success(updated, "Order status updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // ========== Menu Management ==========

    @GetMapping("/{cafeId}/menu")
    public ResponseEntity<ApiResponse<List<MenuItem>>> getCafeMenu(@PathVariable Integer cafeId) {
        try {
            List<MenuItem> items = restaurantService.getMenuItemsByCafe(cafeId);
            return ResponseEntity.ok(ApiResponse.success(items, "Menu items retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping("/{cafeId}/menu")
    public ResponseEntity<ApiResponse<MenuItem>> addMenuItem(
            @PathVariable Integer cafeId,
            @RequestBody MenuItemRequest request) {
        try {
            MenuItem item = restaurantService.addMenuItem(cafeId, request);
            return ResponseEntity.ok(ApiResponse.success(item, "Menu item added successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{cafeId}/menu/{itemId}")
    public ResponseEntity<ApiResponse<MenuItem>> updateMenuItem(
            @PathVariable Integer cafeId,
            @PathVariable Integer itemId,
            @RequestBody MenuItemRequest request) {
        try {
            MenuItem item = restaurantService.updateMenuItem(itemId, cafeId, request);
            return ResponseEntity.ok(ApiResponse.success(item, "Menu item updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{cafeId}/menu/{itemId}")
    public ResponseEntity<ApiResponse<String>> deleteMenuItem(
            @PathVariable Integer cafeId,
            @PathVariable Integer itemId) {
        try {
            restaurantService.deleteMenuItem(itemId, cafeId);
            return ResponseEntity.ok(ApiResponse.success("Item deleted", "Menu item removed"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PatchMapping("/{cafeId}/menu/{itemId}/toggle")
    public ResponseEntity<ApiResponse<MenuItem>> toggleItemAvailability(
            @PathVariable Integer cafeId,
            @PathVariable Integer itemId) {
        try {
            MenuItem item = restaurantService.toggleItemAvailability(itemId, cafeId);
            return ResponseEntity.ok(ApiResponse.success(item, "Item availability toggled"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

