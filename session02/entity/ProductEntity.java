package com.example.session02.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    private Long id;
    private String name;
    private String sku;
    private Double importPrice;
    private Double sellPrice;
    private Integer stockQuantity;
}