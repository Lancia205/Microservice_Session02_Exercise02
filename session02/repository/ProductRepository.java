package com.example.session02.repository;

import com.example.session02.entity.ProductEntity;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    public ProductEntity findById(Long id) {

        return ProductEntity.builder()
                .id(1L)
                .name("Laptop Dell")
                .sku("DELL001")
                .importPrice(15000000.0)
                .sellPrice(18000000.0)
                .stockQuantity(20)
                .build();
    }
}