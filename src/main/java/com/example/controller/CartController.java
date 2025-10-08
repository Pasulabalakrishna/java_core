package com.example.controller;

import com.example.dto.CartItemRequest;
import com.example.entity.Cart;
import com.example.service.ICartService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
@RequestMapping("api/carts/")
public class CartController {

    private final ICartService cartService;

    public CartController(ICartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<Cart> addToCart(@PathVariable Integer userId, @RequestBody CartItemRequest cartItemRequest) {
        cartService.addToCart(userId,cartItemRequest);

        return  null;
    }
}
