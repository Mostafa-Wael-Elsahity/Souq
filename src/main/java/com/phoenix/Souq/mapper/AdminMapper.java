package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.AdminDto;
import com.phoenix.Souq.entity.Admin;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AdminMapper {
    AdminMapper INSTANCE = Mappers.getMapper(AdminMapper.class);

    AdminDto toDto(Admin admin);

    Admin toEntity(AdminDto adminDto);

    List<Admin> toEntityList(List<AdminDto> all);

    List<AdminDto> toDtoList(List<Admin> all);
}