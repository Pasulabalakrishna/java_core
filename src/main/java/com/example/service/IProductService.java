package com.example.service;

import com.example.entity.Product;

public interface IProductService {
    Product insertProduct(Product product);

    Product getProduct(Integer productId);
    Product updateQuantity(Integer productId, Integer quantity);
}
