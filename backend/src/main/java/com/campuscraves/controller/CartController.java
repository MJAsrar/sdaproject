package com.campuscraves.controller;

import com.campuscraves.dto.*;
import com.campuscraves.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    // Get cart
    @GetMapping("/{studentId}")
    public ResponseEntity<ApiResponse<CartDTO>> getCart(@PathVariable Integer studentId) {
        try {
            CartDTO cart = cartService.getCart(studentId);
            return ResponseEntity.ok(ApiResponse.success(cart, "Cart retrieved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Add to cart
    @PostMapping("/{studentId}/add")
    public ResponseEntity<ApiResponse<CartDTO>> addToCart(
            @PathVariable Integer studentId,
            @RequestBody AddToCartRequest request) {
        try {
            CartDTO cart = cartService.addToCart(studentId, request);
            return ResponseEntity.ok(ApiResponse.success(cart, "Item added to cart"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Update cart item
    @PutMapping("/{studentId}/items/{cartItemId}")
    public ResponseEntity<ApiResponse<CartDTO>> updateCartItem(
            @PathVariable Integer studentId,
            @PathVariable Integer cartItemId,
            @RequestBody AddToCartRequest request) {
        try {
            CartDTO cart = cartService.updateCartItem(studentId, cartItemId, request.quantity);
            return ResponseEntity.ok(ApiResponse.success(cart, "Cart item updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Remove from cart
    @DeleteMapping("/{studentId}/items/{cartItemId}")
    public ResponseEntity<ApiResponse<CartDTO>> removeFromCart(
            @PathVariable Integer studentId,
            @PathVariable Integer cartItemId) {
        try {
            CartDTO cart = cartService.removeFromCart(studentId, cartItemId);
            return ResponseEntity.ok(ApiResponse.success(cart, "Item removed from cart"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    // Clear cart
    @DeleteMapping("/{studentId}")
    public ResponseEntity<ApiResponse<String>> clearCart(@PathVariable Integer studentId) {
        try {
            cartService.clearCart(studentId);
            return ResponseEntity.ok(ApiResponse.success("Cart cleared", "Cart is now empty"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

