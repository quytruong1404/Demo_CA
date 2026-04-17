package com.example.demo.infrastructure.configuration;

import com.example.demo.domain.repository.ProductRepository;
import com.example.demo.usecase.CreateProductUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateProductUseCase createProductUseCase(ProductRepository productRepository) {
        // Chúng ta tự tay "nhào nặn" Bean này và đưa cho Spring quản lý
        return new CreateProductUseCase(productRepository);
    }
}