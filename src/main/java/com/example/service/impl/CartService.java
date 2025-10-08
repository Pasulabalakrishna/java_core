package com.example.service.impl;

import com.example.dto.CartItemRequest;
import com.example.entity.Cart;
import com.example.entity.User;
import com.example.repository.ICartRepo;
import com.example.repository.IUserRepo;
import com.example.service.ICartService;

public class CartService implements ICartService {
    private final ICartRepo cartRepo;
    private final IUserRepo userRepo;

    public CartService(ICartRepo cartRepo,IUserRepo userRepo){
        this.cartRepo=cartRepo;
        this.userRepo=userRepo;
    }


    @Override
    public Cart addToCart(Integer userId, CartItemRequest cartItemRequest) {
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
    return null;
    }
}
