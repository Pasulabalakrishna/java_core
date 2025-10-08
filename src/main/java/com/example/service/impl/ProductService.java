package com.example.service.impl;

import com.example.entity.Product;
import com.example.repository.IProductRepo;
import com.example.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProductService {

    @Autowired
    IProductRepo productRepo;

    @Override
    public Product insertProduct(Product product) {
        Product product1=productRepo.save(product);
        return product1!=null?product1:null;
    }

    @Override
    public Product getProduct(Integer productId) {
         return productRepo.findById(productId).orElseThrow(()->new RuntimeException("Product Not found"));
    }

    @Override
    public Product updateQuantity(Integer productId,Integer quantity) {
        Product product= productRepo.findById(productId).orElseThrow(()->new RuntimeException("Product Not found"));
        product.setStock(product.getStock()-quantity);
         productRepo.save(product);
         return product;
    }

}
