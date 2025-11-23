package com.campuscraves.service;

import com.campuscraves.dto.OrderDTO;
import com.campuscraves.dto.UserManagementDTO;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CafeRepository cafeRepository;

    @Autowired
    private DeliveryAgentRepository deliveryAgentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private OrderService orderService;

    // Get all users (students, cafes, agents)
    public List<UserManagementDTO> getAllUsers(String userType) {
        List<UserManagementDTO> users = new ArrayList<>();

        if (userType == null || userType.isEmpty() || userType.equalsIgnoreCase("all")) {
            users.addAll(getAllStudents());
            users.addAll(getAllCafes());
            users.addAll(getAllAgents());
        } else {
            switch (userType.toLowerCase()) {
                case "student":
                    users.addAll(getAllStudents());
                    break;
                case "cafe":
                    users.addAll(getAllCafes());
                    break;
                case "agent":
                case "deliveryagent":
                    users.addAll(getAllAgents());
                    break;
            }
        }

        return users;
    }

    private List<UserManagementDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(s -> new UserManagementDTO(s.studentID, "Student", s.name, s.email,
                        s.phoneNumber, s.isActive, s.createdAt))
                .collect(Collectors.toList());
    }

    private List<UserManagementDTO> getAllCafes() {
        return cafeRepository.findAll().stream()
                .map(c -> new UserManagementDTO(c.cafeID, "Cafe", c.name, c.email,
                        c.phoneNumber, c.isActive, c.createdAt))
                .collect(Collectors.toList());
    }

    private List<UserManagementDTO> getAllAgents() {
        return deliveryAgentRepository.findAll().stream()
                .map(a -> new UserManagementDTO(a.agentID, "DeliveryAgent", a.name, a.email,
                        a.phoneNumber, a.isActive, a.createdAt))
                .collect(Collectors.toList());
    }

    // Toggle user active status
    @Transactional
    public UserManagementDTO toggleUserStatus(String userType, Integer userID) {
        switch (userType.toLowerCase()) {
            case "student":
                Student student = studentRepository.findById(userID)
                        .orElseThrow(() -> new RuntimeException("Student not found"));
                student.isActive = !student.isActive;
                studentRepository.save(student);
                return new UserManagementDTO(student.studentID, "Student", student.name,
                        student.email, student.phoneNumber, student.isActive, student.createdAt);

            case "cafe":
                Cafe cafe = cafeRepository.findById(userID)
                        .orElseThrow(() -> new RuntimeException("Cafe not found"));
                cafe.isActive = !cafe.isActive;
                cafeRepository.save(cafe);
                return new UserManagementDTO(cafe.cafeID, "Cafe", cafe.name,
                        cafe.email, cafe.phoneNumber, cafe.isActive, cafe.createdAt);

            case "agent":
            case "deliveryagent":
                DeliveryAgent agent = deliveryAgentRepository.findById(userID)
                        .orElseThrow(() -> new RuntimeException("Delivery agent not found"));
                agent.isActive = !agent.isActive;
                deliveryAgentRepository.save(agent);
                return new UserManagementDTO(agent.agentID, "DeliveryAgent", agent.name,
                        agent.email, agent.phoneNumber, agent.isActive, agent.createdAt);

            default:
                throw new RuntimeException("Invalid user type");
        }
    }

    // Get system statistics
    public Map<String, Object> getSystemStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalStudents", studentRepository.count());
        stats.put("totalCafes", cafeRepository.count());
        stats.put("totalAgents", deliveryAgentRepository.count());
        stats.put("totalOrders", orderRepository.count());
        stats.put("totalMenuItems", menuItemRepository.count());

        stats.put("activeStudents", studentRepository.findAll().stream()
                .filter(s -> s.isActive).count());
        stats.put("activeCafes", cafeRepository.findAll().stream()
                .filter(c -> c.isActive).count());
        stats.put("activeAgents", deliveryAgentRepository.findAll().stream()
                .filter(a -> a.isActive && a.isAvailable).count());

        // Order statistics
        List<Order> allOrders = orderRepository.findAll();
        stats.put("pendingOrders", allOrders.stream()
                .filter(o -> o.status.equals("Placed") || o.status.equals("Preparing")).count());
        stats.put("completedOrders", allOrders.stream()
                .filter(o -> o.status.equals("Delivered")).count());

        // Revenue statistics
        BigDecimal totalRevenue = allOrders.stream()
                .map(o -> o.totalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.put("totalRevenue", totalRevenue);

        return stats;
    }

    // Get sales report
    public Map<String, Object> getSalesReport(LocalDateTime startDate, LocalDateTime endDate, Integer cafeID) {
        Map<String, Object> report = new HashMap<>();

        List<Order> orders;
        if (cafeID != null) {
            orders = orderRepository.findByCafeID(cafeID);
        } else {
            orders = orderRepository.findAll();
        }

        // Filter by date range
        List<Order> filteredOrders = orders.stream()
                .filter(o -> o.orderDate.isAfter(startDate) && o.orderDate.isBefore(endDate))
                .collect(Collectors.toList());

        BigDecimal totalSales = filteredOrders.stream()
                .map(o -> o.totalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        report.put("startDate", startDate);
        report.put("endDate", endDate);
        report.put("cafeID", cafeID);
        report.put("totalOrders", filteredOrders.size());
        report.put("totalSales", totalSales);
        report.put("averageOrderValue", filteredOrders.isEmpty() ? BigDecimal.ZERO :
                totalSales.divide(BigDecimal.valueOf(filteredOrders.size()), 2, BigDecimal.ROUND_HALF_UP));

        // Orders by status
        Map<String, Long> ordersByStatus = filteredOrders.stream()
                .collect(Collectors.groupingBy(o -> o.status, Collectors.counting()));
        report.put("ordersByStatus", ordersByStatus);

        return report;
    }

    // Get all orders for admin view
    public List<OrderDTO> getAllOrders(String status) {
        List<Order> orders;
        if (status != null && !status.isEmpty()) {
            orders = orderRepository.findByStatus(status);
        } else {
            orders = orderRepository.findAll();
        }
        return orders.stream()
                .map(order -> orderService.getOrderDetails(order.orderID))
                .collect(Collectors.toList());
    }
}

