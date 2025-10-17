package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.CartDto;
import com.phoenix.Souq.entity.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartMapper {
    CartMapper INSTANCE = Mappers.getMapper(CartMapper.class);

    CartDto toDto(Cart cart);

    Cart toEntity(CartDto cartDto);

    Cart toEntity(Cart cart);

    List<Cart> toDtoList(List<Cart> all);
}
