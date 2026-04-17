package com.example.demo.presenter.controller;

import com.example.demo.domain.model.Product;
import com.example.demo.usecase.CreateProductUseCase;
// THÊM CÁC DÒNG IMPORT DƯỚI ĐÂY
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;

    public ProductController(CreateProductUseCase useCase) {
        this.createProductUseCase = useCase;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return createProductUseCase.execute(product);
    }
}