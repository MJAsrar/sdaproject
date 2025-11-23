package com.campuscraves.repository;

import com.campuscraves.model.DeliveryAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent, Integer> {
    Optional<DeliveryAgent> findByEmail(String email);
    Boolean existsByEmail(String email);
    List<DeliveryAgent> findByIsAvailableTrue();
}

