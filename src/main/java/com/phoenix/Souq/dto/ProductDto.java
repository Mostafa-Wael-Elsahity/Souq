package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class ProductDto {

    private String name;
    private Double price;
    private String description;
    private String imageUrl;
    private String password;

    @NotNull
    private Integer stockQuantity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String owner;
    private String category;
}