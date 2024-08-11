package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.OrderDto;
import com.phoenix.Souq.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    Order toEntity(OrderDto orderDto);

    OrderDto toDto(Order order);
    List<OrderDto> toDtoList(List<Order> orders);
}