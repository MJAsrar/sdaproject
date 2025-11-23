package com.campuscraves.repository;

import com.campuscraves.model.DeliveryHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeliveryHistoryRepository extends JpaRepository<DeliveryHistory, Integer> {
    List<DeliveryHistory> findByAgentID(Integer agentID);
}

