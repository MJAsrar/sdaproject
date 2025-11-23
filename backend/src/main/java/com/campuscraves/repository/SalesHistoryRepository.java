package com.campuscraves.repository;

import com.campuscraves.model.SalesHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SalesHistoryRepository extends JpaRepository<SalesHistory, Integer> {
    List<SalesHistory> findByCafeID(Integer cafeID);
}

