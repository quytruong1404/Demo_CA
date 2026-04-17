package com.example.demo.usecase;

import com.example.demo.domain.model.Product;
import com.example.demo.domain.repository.ProductRepository;

public class CreateProductUseCase {
    private final ProductRepository repository;

    public CreateProductUseCase(ProductRepository repository) {
        this.repository = repository;
    }

    public Product execute(Product product) {
        // Có thể thêm logic kiểm tra giá, tên ở đây
        return repository.save(product);
    }
}
