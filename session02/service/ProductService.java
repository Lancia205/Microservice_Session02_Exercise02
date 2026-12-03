package com.example.session02.service;

import com.example.session02.dto.ProductResponseDTO;
import com.example.session02.entity.ProductEntity;
import com.example.session02.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponseDTO getProductById(Long id) {

        ProductEntity product = productRepository.findById(id);

        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .sellPrice(product.getSellPrice())
                .build();
    }
}