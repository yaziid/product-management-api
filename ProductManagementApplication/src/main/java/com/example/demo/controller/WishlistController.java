package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.WishlistItem;
import com.example.demo.service.WishlistService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {
    
    private final WishlistService wishlistService;
    
    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }
    
    @GetMapping
    public ResponseEntity<List<WishlistItem>> getWishlist(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(wishlistService.getUserWishlist(email));
    }
    
    @PostMapping
    public ResponseEntity<WishlistItem> addToWishlist(@RequestBody Map<String, Long> request,
                                                      Authentication authentication) {
        String email = authentication.getName();
        Long productId = request.get("productId");
        WishlistItem wishlistItem = wishlistService.addToWishlist(email, productId);
        return ResponseEntity.ok(wishlistItem);
    }
    
    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable Long productId,
                                                   Authentication authentication) {
        String email = authentication.getName();
        wishlistService.removeFromWishlist(email, productId);
        return ResponseEntity.noContent().build();
    }
}