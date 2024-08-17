package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.RegistrationCustomerDto;
import com.phoenix.Souq.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationCustomerMapper {
    RegistrationCustomerMapper INSTANCE = Mappers.getMapper(RegistrationCustomerMapper.class);

    RegistrationCustomerDto toDto(Customer customer);

    Customer toEntity(RegistrationCustomerDto registrationCustomerDto);

    List<Customer> toEntityList(List<RegistrationCustomerDto> all);

    List<RegistrationCustomerDto> toDtoList(List<Customer> all);
}