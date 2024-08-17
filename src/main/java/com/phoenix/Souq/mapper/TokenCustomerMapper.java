package com.phoenix.Souq.mapper;


import com.phoenix.Souq.dto.TokenCustomerDto;
import com.phoenix.Souq.entity.TokenCustomer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TokenCustomerMapper {
    TokenCustomerMapper INSTANCE = Mappers.getMapper(TokenCustomerMapper.class);

    TokenCustomerDto toDto(TokenCustomer tokenCustomer);

    TokenCustomer toEntity(TokenCustomerDto tokenCustomerDto);
}
