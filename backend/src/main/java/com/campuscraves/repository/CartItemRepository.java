package com.campuscraves.repository;

import com.campuscraves.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByCartID(Integer cartID);
    Optional<CartItem> findByCartIDAndItemID(Integer cartID, Integer itemID);
    void deleteByCartID(Integer cartID);
}

