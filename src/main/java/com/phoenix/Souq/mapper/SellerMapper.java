package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.SellerDto;
import com.phoenix.Souq.entity.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SellerMapper {

    SellerMapper INSTANCE = Mappers.getMapper(SellerMapper.class);

    SellerDto toSellerDto(Seller seller);

    Seller toSeller(SellerDto sellerDto);

    List<SellerDto> toDtoList(List<Seller> all);
}
