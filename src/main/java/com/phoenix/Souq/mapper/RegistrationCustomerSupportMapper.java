package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.RegistrationCustomerSupportDto;
import com.phoenix.Souq.entity.CustomerSupport;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RegistrationCustomerSupportMapper {
    RegistrationCustomerSupportMapper INSTANCE = Mappers.getMapper(RegistrationCustomerSupportMapper.class);

    RegistrationCustomerSupportDto toDto(CustomerSupport customerSupport);

    CustomerSupport toEntity(RegistrationCustomerSupportDto registrationCustomerSupportDto);
}
