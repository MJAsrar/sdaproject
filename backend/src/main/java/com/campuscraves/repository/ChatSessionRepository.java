package com.campuscraves.repository;

import com.campuscraves.model.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, Integer> {
    List<ChatSession> findByStudentID(Integer studentID);
    List<ChatSession> findByCafeID(Integer cafeID);
    List<ChatSession> findByAgentID(Integer agentID);
    Optional<ChatSession> findByOrderID(Integer orderID);
    List<ChatSession> findByStudentIDAndStatus(Integer studentID, String status);
}

