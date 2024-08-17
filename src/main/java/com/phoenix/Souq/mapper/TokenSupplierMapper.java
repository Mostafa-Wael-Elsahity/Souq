package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.TokenSupplierDto;
import com.phoenix.Souq.entity.TokenSupplier;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TokenSupplierMapper {
    TokenSupplierMapper INSTANCE = Mappers.getMapper(TokenSupplierMapper.class);

    TokenSupplierDto toDto(TokenSupplier tokenSupplier);

    TokenSupplier toEntity(TokenSupplierDto tokenSupplierDto);
}
