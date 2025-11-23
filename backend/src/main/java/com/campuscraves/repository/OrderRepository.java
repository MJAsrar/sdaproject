package com.campuscraves.repository;

import com.campuscraves.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByStudentID(Integer studentID);
    List<Order> findByCafeID(Integer cafeID);
    List<Order> findByStatus(String status);
    List<Order> findByCafeIDAndStatus(Integer cafeID, String status);
    List<Order> findByStudentIDOrderByOrderDateDesc(Integer studentID);
    List<Order> findByCafeIDOrderByOrderDateDesc(Integer cafeID);
    
    // For delivery agent
    List<Order> findByAgentID(Integer agentID);
    List<Order> findByAgentIDAndStatus(Integer agentID, String status);
    List<Order> findByStatusAndAgentIDIsNull(String status);
}

