package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.DeliveryDto;
import com.phoenix.Souq.entity.Delivery;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {
    DeliveryMapper INSTANCE = Mappers.getMapper(DeliveryMapper.class);

    Delivery toEntity(DeliveryDto deliveryDto);

    DeliveryDto toDto(Delivery delivery);

    List<DeliveryDto> toDtoList(List<Delivery> deliveries);

    List<Delivery> toEntityList(List<DeliveryDto> deliveryDtos);
}
