package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.CustomerDto;
import com.phoenix.Souq.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    CustomerDto toDto(Customer customer);

    Customer toEntity(CustomerDto customerDto);

    List<Customer> toEntityList(List<CustomerDto> all);

    List<CustomerDto> toDtoList(List<Customer> all);
}