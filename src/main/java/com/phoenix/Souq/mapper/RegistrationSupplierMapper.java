package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.RegistrationSupplierDto;
import com.phoenix.Souq.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationSupplierMapper {
    RegistrationSupplierMapper INSTANCE = Mappers.getMapper(RegistrationSupplierMapper.class);

    RegistrationSupplierDto toDto(Supplier supplier);

    Supplier toEntity(RegistrationSupplierDto registrationSupplierDto);

    List<Supplier> toEntityList(List<RegistrationSupplierDto> all);

    List<RegistrationSupplierDto> toDtoList(List<Supplier> all);
}