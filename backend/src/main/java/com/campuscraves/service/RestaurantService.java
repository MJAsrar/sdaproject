package com.campuscraves.service;

import com.campuscraves.dto.MenuItemRequest;
import com.campuscraves.model.MenuItem;
import com.campuscraves.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // Get all menu items for a cafe
    public List<MenuItem> getMenuItemsByCafe(Integer cafeID) {
        return menuItemRepository.findByCafeID(cafeID);
    }

    // Add new menu item
    @Transactional
    public MenuItem addMenuItem(Integer cafeID, MenuItemRequest request) {
        MenuItem item = new MenuItem();
        item.cafeID = cafeID;
        item.name = request.name;
        item.description = request.description;
        item.price = request.price;
        item.category = request.category;
        item.imageURL = request.imageURL;
        item.isAvailable = request.isAvailable != null ? request.isAvailable : true;
        item.createdAt = LocalDateTime.now();

        return menuItemRepository.save(item);
    }

    // Update menu item
    @Transactional
    public MenuItem updateMenuItem(Integer itemID, Integer cafeID, MenuItemRequest request) {
        MenuItem item = menuItemRepository.findById(itemID)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        // Verify item belongs to this cafe
        if (!item.cafeID.equals(cafeID)) {
            throw new RuntimeException("Unauthorized: Item does not belong to this cafe");
        }

        item.name = request.name;
        item.description = request.description;
        item.price = request.price;
        item.category = request.category;
        item.imageURL = request.imageURL;
        item.isAvailable = request.isAvailable;

        return menuItemRepository.save(item);
    }

    // Delete menu item (soft delete by marking unavailable)
    @Transactional
    public void deleteMenuItem(Integer itemID, Integer cafeID) {
        MenuItem item = menuItemRepository.findById(itemID)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        // Verify item belongs to this cafe
        if (!item.cafeID.equals(cafeID)) {
            throw new RuntimeException("Unauthorized: Item does not belong to this cafe");
        }

        item.isAvailable = false;
        menuItemRepository.save(item);
    }

    // Toggle menu item availability
    @Transactional
    public MenuItem toggleItemAvailability(Integer itemID, Integer cafeID) {
        MenuItem item = menuItemRepository.findById(itemID)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        // Verify item belongs to this cafe
        if (!item.cafeID.equals(cafeID)) {
            throw new RuntimeException("Unauthorized: Item does not belong to this cafe");
        }

        item.isAvailable = !item.isAvailable;
        return menuItemRepository.save(item);
    }
}

