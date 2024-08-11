package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.SupplierDto;
import com.phoenix.Souq.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SupplierMapper {
    SupplierMapper INSTANCE = Mappers.getMapper(SupplierMapper.class);

    SupplierDto toDto(Supplier supplier);

    Supplier toEntity(SupplierDto supplierDto);

    List<SupplierDto> toDtoList(List<Supplier> suppliers);

    List<Supplier> toEntityList(List<SupplierDto> supplierDtos);

}
