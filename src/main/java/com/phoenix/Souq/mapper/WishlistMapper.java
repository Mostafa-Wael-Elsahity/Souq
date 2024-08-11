package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.WishlistDto;
import com.phoenix.Souq.entity.Wishlist;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WishlistMapper {
    WishlistMapper INSTANCE = Mappers.getMapper(WishlistMapper.class);

    Wishlist toEntity(WishlistDto wishlistDto);

    WishlistDto toDto(Wishlist wishlist);

    List<WishlistDto> toDtoList(List<Wishlist> wishlistList);

    List<Wishlist> toEntityList(List<WishlistDto> wishlistDtoList);
}
