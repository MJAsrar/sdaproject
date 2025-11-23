package com.campuscraves.repository;

import com.campuscraves.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Integer> {
    List<ChatMessage> findBySessionIDOrderByTimestampAsc(Integer sessionID);
    Long countBySessionIDAndIsReadFalse(Integer sessionID);
}

