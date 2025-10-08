package com.example.service;

import com.example.dto.CartItemRequest;
import com.example.entity.Cart;

public interface ICartService {

     addToCart(Integer userId, CartItemRequest cartItemRequest);
}
