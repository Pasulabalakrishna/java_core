package com.example.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class CartItem {
    private int itemId;
    private Cart cart;
    private Product product;
    private int quantity;

}
