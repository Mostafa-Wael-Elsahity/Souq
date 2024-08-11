package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.CustomerSupportDto;
import com.phoenix.Souq.entity.CustomerSupport;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerSupportMapper {
    CustomerSupportMapper INSTANCE = Mappers.getMapper(CustomerSupportMapper.class);

    CustomerSupportDto toDto(CustomerSupport customerSupport);

    List<CustomerSupportDto> toDtoList(List<CustomerSupport> customerSupports);

    List<CustomerSupport> toEntityList(List<CustomerSupportDto> customerSupportDtos);

    CustomerSupport toEntity(CustomerSupportDto customerSupportDto);
}
