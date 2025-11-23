package com.campuscraves.service;

import com.campuscraves.dto.*;
import com.campuscraves.model.*;
import com.campuscraves.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private StudentRepository studentRepository;

    // Get or create cart for student
    @Transactional
    public Cart getOrCreateCart(Integer studentID) {
        return cartRepository.findByStudentID(studentID)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.studentID = studentID;
                    cart.totalAmount = BigDecimal.ZERO;
                    cart.lastUpdated = LocalDateTime.now();
                    return cartRepository.save(cart);
                });
    }

    // Get cart with items
    public CartDTO getCart(Integer studentID) {
        Cart cart = getOrCreateCart(studentID);
        List<CartItem> cartItems = cartItemRepository.findByCartID(cart.cartID);
        
        List<CartItemDTO> itemDTOs = cartItems.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());

        return new CartDTO(cart.cartID, cart.studentID, cart.totalAmount, itemDTOs);
    }

    // Add item to cart
    @Transactional
    public CartDTO addToCart(Integer studentID, AddToCartRequest request) {
        Cart cart = getOrCreateCart(studentID);
        
        MenuItem menuItem = menuItemRepository.findById(request.itemID)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        if (!menuItem.isAvailable) {
            throw new RuntimeException("Item is not available");
        }

        // Check if item already in cart
        CartItem existingItem = cartItemRepository.findByCartIDAndItemID(cart.cartID, request.itemID).orElse(null);
        
        if (existingItem != null) {
            // Update quantity
            existingItem.quantity += request.quantity;
            existingItem.subTotal = menuItem.price.multiply(BigDecimal.valueOf(existingItem.quantity));
            cartItemRepository.save(existingItem);
        } else {
            // Add new item
            CartItem cartItem = new CartItem();
            cartItem.cartID = cart.cartID;
            cartItem.itemID = request.itemID;
            cartItem.quantity = request.quantity;
            cartItem.itemPrice = menuItem.price;
            cartItem.subTotal = menuItem.price.multiply(BigDecimal.valueOf(request.quantity));
            cartItem.addedAt = LocalDateTime.now();
            cartItemRepository.save(cartItem);
        }

        // Update cart total
        updateCartTotal(cart.cartID);
        
        return getCart(studentID);
    }

    // Update cart item quantity
    @Transactional
    public CartDTO updateCartItem(Integer studentID, Integer cartItemID, Integer quantity) {
        Cart cart = getOrCreateCart(studentID);
        
        CartItem cartItem = cartItemRepository.findById(cartItemID)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!cartItem.cartID.equals(cart.cartID)) {
            throw new RuntimeException("Cart item does not belong to this cart");
        }

        if (quantity <= 0) {
            cartItemRepository.delete(cartItem);
        } else {
            cartItem.quantity = quantity;
            cartItem.subTotal = cartItem.itemPrice.multiply(BigDecimal.valueOf(quantity));
            cartItemRepository.save(cartItem);
        }

        updateCartTotal(cart.cartID);
        return getCart(studentID);
    }

    // Remove item from cart
    @Transactional
    public CartDTO removeFromCart(Integer studentID, Integer cartItemID) {
        Cart cart = getOrCreateCart(studentID);
        
        CartItem cartItem = cartItemRepository.findById(cartItemID)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!cartItem.cartID.equals(cart.cartID)) {
            throw new RuntimeException("Cart item does not belong to this cart");
        }

        cartItemRepository.delete(cartItem);
        updateCartTotal(cart.cartID);
        
        return getCart(studentID);
    }

    // Clear cart
    @Transactional
    public void clearCart(Integer studentID) {
        Cart cart = getOrCreateCart(studentID);
        cartItemRepository.deleteByCartID(cart.cartID);
        cart.totalAmount = BigDecimal.ZERO;
        cart.lastUpdated = LocalDateTime.now();
        cartRepository.save(cart);
    }

    // Get cart items (for order creation)
    public List<CartItem> getCartItems(Integer studentID) {
        Cart cart = getOrCreateCart(studentID);
        return cartItemRepository.findByCartID(cart.cartID);
    }

    // Update cart total
    private void updateCartTotal(Integer cartID) {
        List<CartItem> items = cartItemRepository.findByCartID(cartID);
        BigDecimal total = items.stream()
                .map(item -> item.subTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Cart cart = cartRepository.findById(cartID)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
        cart.totalAmount = total;
        cart.lastUpdated = LocalDateTime.now();
        cartRepository.save(cart);
    }

    // Convert CartItem to DTO
    private CartItemDTO convertToDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.cartItemID = item.cartItemID;
        dto.itemID = item.itemID;
        dto.itemPrice = item.itemPrice;
        dto.quantity = item.quantity;
        dto.subTotal = item.subTotal;

        // Get menu item details
        menuItemRepository.findById(item.itemID).ifPresent(m -> {
            dto.itemName = m.name;
            dto.imageURL = m.imageURL;
        });

        return dto;
    }
}

