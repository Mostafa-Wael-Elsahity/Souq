package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.RegistrationSellerDto;
import com.phoenix.Souq.entity.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationSellerMapper {
    RegistrationSellerMapper INSTANCE = Mappers.getMapper(RegistrationSellerMapper.class);

    RegistrationSellerDto toDto(Seller seller);

    Seller toEntity(RegistrationSellerDto registrationSellerDto);

    List<Seller> toEntityList(List<RegistrationSellerDto> all);

    List<RegistrationSellerDto> toDtoList(List<Seller> all);
}