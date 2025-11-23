package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.model.DeliveryAgent;
import com.campuscraves.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery")
@CrossOrigin(origins = "*")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // Get available orders for delivery
    @GetMapping("/available-orders")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getAvailableOrders() {
        try {
            List<OrderDTO> orders = deliveryService.getAvailableOrders();
            return ResponseEntity.ok(ApiResponse.success(orders, "Available orders retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get orders for a specific delivery agent
    @GetMapping("/agent/{agentId}/orders")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getAgentOrders(
            @PathVariable Integer agentId,
            @RequestParam(required = false) String status) {
        try {
            List<OrderDTO> orders = deliveryService.getAgentOrders(agentId, status);
            return ResponseEntity.ok(ApiResponse.success(orders, "Agent orders retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Accept an order for delivery
    @PostMapping("/agent/{agentId}/accept/{orderId}")
    public ResponseEntity<ApiResponse<OrderDTO>> acceptOrder(
            @PathVariable Integer agentId,
            @PathVariable Integer orderId) {
        try {
            OrderDTO order = deliveryService.acceptOrder(orderId, agentId);
            return ResponseEntity.ok(ApiResponse.success(order, "Order accepted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Update delivery status
    @PutMapping("/agent/{agentId}/orders/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderDTO>> updateDeliveryStatus(
            @PathVariable Integer agentId,
            @PathVariable Integer orderId,
            @RequestBody UpdateOrderStatusRequest request) {
        try {
            OrderDTO order = deliveryService.updateDeliveryStatus(orderId, agentId, request);
            return ResponseEntity.ok(ApiResponse.success(order, "Delivery status updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Complete delivery
    @PostMapping("/agent/{agentId}/orders/{orderId}/complete")
    public ResponseEntity<ApiResponse<OrderDTO>> completeDelivery(
            @PathVariable Integer agentId,
            @PathVariable Integer orderId) {
        try {
            OrderDTO order = deliveryService.completeDelivery(orderId, agentId);
            return ResponseEntity.ok(ApiResponse.success(order, "Delivery completed"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Toggle agent availability
    @PatchMapping("/agent/{agentId}/toggle-availability")
    public ResponseEntity<ApiResponse<DeliveryAgent>> toggleAvailability(
            @PathVariable Integer agentId) {
        try {
            DeliveryAgent agent = deliveryService.toggleAvailability(agentId);
            String status = agent.isAvailable ? "available" : "unavailable";
            return ResponseEntity.ok(ApiResponse.success(agent, "Agent is now " + status));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Get agent profile
    @GetMapping("/agent/{agentId}/profile")
    public ResponseEntity<ApiResponse<DeliveryAgent>> getAgentProfile(
            @PathVariable Integer agentId) {
        try {
            DeliveryAgent agent = deliveryService.getAgentProfile(agentId);
            return ResponseEntity.ok(ApiResponse.success(agent, "Agent profile retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

