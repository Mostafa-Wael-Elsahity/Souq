package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.TokenSellerDto;
import com.phoenix.Souq.entity.TokenSeller;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface TokenSellerMapper {
    TokenSellerMapper INSTANCE = Mappers.getMapper(TokenSellerMapper.class);

    TokenSellerDto toDto(TokenSeller tokenSeller);

    TokenSeller toEntity(TokenSellerDto tokenSellerDto);
}
