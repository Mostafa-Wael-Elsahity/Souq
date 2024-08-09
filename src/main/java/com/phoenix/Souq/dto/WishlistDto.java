package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Setter
@Getter
public class WishlistDto {
    private CustomerDto customerDto;
    private Set<ProductDto> productsDto;
}
