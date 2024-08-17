package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.TokenAdminDto;
import com.phoenix.Souq.entity.TokenAdmin;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TokenAdminMapper {
    TokenAdminMapper INSTANCE = Mappers.getMapper(TokenAdminMapper.class);

    TokenAdminDto toDto(TokenAdmin tokenAdmin);

    TokenAdmin toEntity(TokenAdminDto tokenAdminDto);

}
