package com.campuscraves.service;

import com.campuscraves.dto.*;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CafeRepository cafeRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    // Get orders by cafe (for restaurant staff)
    public List<OrderDTO> getOrdersByCafe(Integer cafeID, String status) {
        List<Order> orders;
        if (status != null && !status.isEmpty()) {
            orders = orderRepository.findByCafeIDAndStatus(cafeID, status);
        } else {
            orders = orderRepository.findByCafeID(cafeID);
        }
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Update order status
    @Transactional
    public OrderDTO updateOrderStatus(Integer orderID, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        order.status = request.status;
        orderRepository.save(order);
        return convertToDTO(order);
    }

    // Get order details
    public OrderDTO getOrderDetails(Integer orderID) {
        Order order = orderRepository.findById(orderID)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return convertToDTO(order);
    }

    // Convert Order entity to DTO
    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.orderID = order.orderID;
        dto.studentID = order.studentID;
        dto.cafeID = order.cafeID;
        dto.deliveryAgentID = order.agentID;
        dto.totalAmount = order.totalAmount;
        dto.status = order.status;
        dto.deliveryAddress = order.pickupPoint;
        dto.specialInstructions = order.specialInstructions;
        dto.createdAt = order.orderDate;
        dto.updatedAt = order.orderDate;

        // Get student name
        studentRepository.findById(order.studentID).ifPresent(s -> dto.studentName = s.name);
        
        // Get cafe name
        cafeRepository.findById(order.cafeID).ifPresent(c -> dto.cafeName = c.name);
        
        // Get delivery agent name
        if (order.agentID != null) {
            deliveryAgentRepository.findById(order.agentID)
                    .ifPresent(d -> dto.deliveryAgentName = d.name);
        }

        // Get order items
        List<OrderItem> orderItems = orderItemRepository.findByOrderID(order.orderID);
        dto.items = orderItems.stream().map(this::convertOrderItemToDTO).collect(Collectors.toList());

        return dto;
    }

    private OrderItemDTO convertOrderItemToDTO(OrderItem item) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.orderItemID = item.lineItemID;
        dto.itemID = item.itemID;
        dto.quantity = item.quantity;
        dto.priceAtOrder = item.itemPrice;
        dto.specialRequests = null;

        // Get menu item name
        menuItemRepository.findById(item.itemID).ifPresent(m -> dto.itemName = m.name);

        return dto;
    }
}

