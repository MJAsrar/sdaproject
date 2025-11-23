package com.campuscraves.service;

import com.campuscraves.dto.OrderDTO;
import com.campuscraves.dto.UpdateOrderStatusRequest;
import com.campuscraves.model.DeliveryAgent;
import com.campuscraves.model.Order;
import com.campuscraves.repository.DeliveryAgentRepository;
import com.campuscraves.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeliveryService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    @Autowired
    private OrderService orderService;

    // Get available orders for delivery (orders that are ready but not yet assigned)
    public List<OrderDTO> getAvailableOrders() {
        List<Order> orders = orderRepository.findByStatusAndAgentIDIsNull("Ready");
        return orders.stream()
                .map(order -> orderService.getOrderDetails(order.orderID))
                .collect(Collectors.toList());
    }

    // Get orders assigned to a specific delivery agent
    public List<OrderDTO> getAgentOrders(Integer agentID, String status) {
        List<Order> orders;
        if (status != null && !status.isEmpty()) {
            orders = orderRepository.findByAgentIDAndStatus(agentID, status);
        } else {
            orders = orderRepository.findByAgentID(agentID);
        }
        return orders.stream()
                .map(order -> orderService.getOrderDetails(order.orderID))
                .collect(Collectors.toList());
    }

    // Accept an order for delivery
    @Transactional
    public OrderDTO acceptOrder(Integer orderID, Integer agentID) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Check if order is available for pickup
        if (!order.status.equals("Ready")) {
            throw new RuntimeException("Order is not ready for pickup");
        }

        if (order.agentID != null) {
            throw new RuntimeException("Order already assigned to another agent");
        }

        // Check if agent is available
        DeliveryAgent agent = deliveryAgentRepository.findById(agentID)
                .orElseThrow(() -> new RuntimeException("Delivery agent not found"));

        if (!agent.isAvailable) {
            throw new RuntimeException("Agent is not available");
        }

        order.agentID = agentID;
        order.status = "Dispatched";
        orderRepository.save(order);
        return orderService.getOrderDetails(orderID);
    }

    // Update delivery status
    @Transactional
    public OrderDTO updateDeliveryStatus(Integer orderID, Integer agentID, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Verify order is assigned to this agent
        if (order.agentID == null || !order.agentID.equals(agentID)) {
            throw new RuntimeException("Order is not assigned to this agent");
        }

        order.status = request.status;
        orderRepository.save(order);
        return orderService.getOrderDetails(orderID);
    }

    // Complete delivery
    @Transactional
    public OrderDTO completeDelivery(Integer orderID, Integer agentID) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Verify order is assigned to this agent
        if (order.agentID == null || !order.agentID.equals(agentID)) {
            throw new RuntimeException("Order is not assigned to this agent");
        }

        order.status = "Delivered";
        orderRepository.save(order);
        return orderService.getOrderDetails(orderID);
    }

    // Toggle agent availability
    @Transactional
    public DeliveryAgent toggleAvailability(Integer agentID) {
        DeliveryAgent agent = deliveryAgentRepository.findById(agentID)
                .orElseThrow(() -> new RuntimeException("Delivery agent not found"));

        agent.isAvailable = !agent.isAvailable;
        return deliveryAgentRepository.save(agent);
    }

    // Get agent profile
    public DeliveryAgent getAgentProfile(Integer agentID) {
        return deliveryAgentRepository.findById(agentID)
                .orElseThrow(() -> new RuntimeException("Delivery agent not found"));
    }
}

