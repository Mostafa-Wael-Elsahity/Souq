package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.RegistrationAdminDto;
import com.phoenix.Souq.entity.Admin;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RegistrationAdminMapper {
    RegistrationAdminMapper INSTANCE = Mappers.getMapper(RegistrationAdminMapper.class);

    RegistrationAdminDto toDto(Admin registrationAdmin);

    Admin toEntity(RegistrationAdminDto registrationAdminDto);

    List<Admin> toEntityList(List<RegistrationAdminDto> all);

    List<RegistrationAdminDto> toDtoList(List<Admin> all);
}