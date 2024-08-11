package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.InventoryDto;
import com.phoenix.Souq.entity.Inventory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InventoryMapper {
    InventoryMapper INSTANCE = Mappers.getMapper(InventoryMapper.class);

    Inventory toEntity(InventoryDto inventoryDto);

    InventoryDto toDto(Inventory inventory);

    List<InventoryDto> toDtoList(List<Inventory> inventories);

    List<Inventory> toEntityList(List<InventoryDto> inventoryDtos);
}
