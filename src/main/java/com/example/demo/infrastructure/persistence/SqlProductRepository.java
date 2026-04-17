package com.example.demo.infrastructure.persistence;

import com.example.demo.domain.model.Product;
import com.example.demo.domain.repository.ProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SqlProductRepository implements ProductRepository {
    private final JpaProductRepository jpaRepository;

    public SqlProductRepository(JpaProductRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Product save(Product product) {
        // 1. Chuyển từ Domain Model -> Entity của Database
        ProductEntity entity = new ProductEntity();
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());

        // 2. Lưu vào DB
        ProductEntity savedEntity = jpaRepository.save(entity);

        // 3. Trả về Domain Model (có thể kèm ID đã sinh ra)
        product.setId(savedEntity.getId());
        return product;
    }
    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll().stream()
                .map(entity -> {
                    Product p = new Product();
                    p.setId(entity.getId());
                    p.setName(entity.getName());
                    p.setPrice(entity.getPrice());
                    return p;
                }).collect(Collectors.toList());
    }
}