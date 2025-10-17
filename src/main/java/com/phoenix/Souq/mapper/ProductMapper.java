package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.ProductDto;
import com.phoenix.Souq.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    ProductDto toDto(Product product);

    Product toEntity(ProductDto productDto);

    List<ProductDto> toDtoList(List<Product> all);

    List<Product> toEntityList(List<ProductDto> productDtoList);
}