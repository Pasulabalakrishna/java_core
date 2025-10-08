package com.example.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Product {
    private int productId;
    private String name;
    private int stock;
    private double price;
    private String category;
//            "Electronics" --> phones.. all
//            "Clothing"
//            "Groceries"
//            "Books"
}
