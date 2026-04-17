package com.example.demo.domain.repository;

import com.example.demo.domain.model.Product;

import java.util.List;

public interface ProductRepository {
    Product save(Product product);
    List<Product> findAll();
}
