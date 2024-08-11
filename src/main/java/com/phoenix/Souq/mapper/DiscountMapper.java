package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.DiscountDto;
import com.phoenix.Souq.entity.Discount;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper(componentModel = "spring")
public interface DiscountMapper {
    DiscountMapper INSTANCE = Mappers.getMapper(DiscountMapper.class);

    DiscountDto toDto(Discount discount);

    Discount toEntity(DiscountDto discount);

    List<DiscountDto> toDtoList(List<Discount> discounts);

    List<Discount> toEntityList(List<DiscountDto> discountDtos);
}
