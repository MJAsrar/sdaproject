package com.campuscraves.controller;

import com.campuscraves.model.MenuItem;
import com.campuscraves.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @GetMapping("/items")
    public Map<String, Object> getAllMenuItems() {
        List<MenuItem> items = menuItemRepository.findByIsAvailableTrue();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Menu items retrieved successfully");
        response.put("data", items);
        return response;
    }

    @GetMapping("/categories")
    public Map<String, Object> getCategories() {
        List<MenuItem> allItems = menuItemRepository.findAll();
        List<String> categories = new java.util.ArrayList<>();
        for (MenuItem item : allItems) {
            if (!categories.contains(item.category)) {
                categories.add(item.category);
            }
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Categories retrieved successfully");
        response.put("data", categories);
        return response;
    }
}

