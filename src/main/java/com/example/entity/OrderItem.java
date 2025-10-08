package com.example.entity;

import jakarta.persistence.ManyToOne;

public class OrderItem {
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;

    private Integer quantity;
}
