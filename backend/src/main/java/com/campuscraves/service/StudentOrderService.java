package com.campuscraves.service;

import com.campuscraves.dto.*;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentOrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // Place order from cart
    @Transactional
    public OrderDTO placeOrder(Integer studentID, CreateOrderRequest request) {
        List<CartItem> cartItems = cartService.getCartItems(studentID);
        
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Create order
        Order order = new Order();
        order.studentID = studentID;
        order.cafeID = request.cafeID;
        order.orderDate = LocalDateTime.now();
        order.orderType = request.orderType;
        order.status = "Placed";
        order.tableNumber = request.tableNumber;
        order.pickupPoint = request.pickupPoint;
        order.specialInstructions = request.specialInstructions;
        
        // Calculate total
        BigDecimal total = cartItems.stream()
                .map(item -> item.subTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.totalAmount = total;

        order = orderRepository.save(order);

        // Create order items from cart items
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.orderID = order.orderID;
            orderItem.itemID = cartItem.itemID;
            orderItem.quantity = cartItem.quantity;
            orderItem.itemPrice = cartItem.itemPrice;
            orderItem.subTotal = cartItem.subTotal;
            orderItemRepository.save(orderItem);
        }

        // Clear cart after successful order
        cartService.clearCart(studentID);

        return orderService.getOrderDetails(order.orderID);
    }

    // Get student's orders
    public List<OrderDTO> getStudentOrders(Integer studentID) {
        List<Order> orders = orderRepository.findByStudentIDOrderByOrderDateDesc(studentID);
        return orders.stream()
                .map(order -> orderService.getOrderDetails(order.orderID))
                .collect(Collectors.toList());
    }
}

