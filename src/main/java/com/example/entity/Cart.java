package com.example.entity;

import jakarta.persistence.Entity;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Cart {
    private int cartId;
    private User user;
    private List<CartItem> cartItems = new ArrayList<>();



}
