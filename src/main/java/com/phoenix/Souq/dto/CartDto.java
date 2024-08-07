package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class CartDto {
    private Integer quantity;
    private Double totalPrice;
}
