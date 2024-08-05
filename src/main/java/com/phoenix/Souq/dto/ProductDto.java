package com.phoenix.Souq.dto;

import lombok.Data;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private String imageUrl;
    private Integer stockQuantity;
    private String createdAt;
    private String updatedAt;
    private String owner;
    private String category;
}