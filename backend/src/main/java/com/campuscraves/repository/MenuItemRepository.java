package com.campuscraves.repository;

import com.campuscraves.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
    List<MenuItem> findByCafeID(Integer cafeID);
    List<MenuItem> findByCategory(String category);
    List<MenuItem> findByIsAvailableTrue();
    List<MenuItem> findByCafeIDAndIsAvailableTrue(Integer cafeID);
    List<MenuItem> findByCategoryAndIsAvailableTrue(String category);
    List<MenuItem> findByNameContainingIgnoreCaseAndIsAvailableTrue(String name);
}

