package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.TokenCustomerSupportDto;
import com.phoenix.Souq.entity.TokenCustomerSupport;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TokenCustomerSupportMapper {
    TokenCustomerSupportDto INSTANCE = Mappers.getMapper(TokenCustomerSupportDto.class);

    TokenCustomerSupportDto toDto(TokenCustomerSupport tokenCustomerSupport);

    TokenCustomerSupport toEntity(TokenCustomerSupportDto tokenCustomerSupportDto);
}
