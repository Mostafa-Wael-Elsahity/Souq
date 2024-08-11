package com.phoenix.Souq.mapper;

import com.phoenix.Souq.dto.ReviewDto;
import com.phoenix.Souq.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    ReviewMapper INSTANCE = Mappers.getMapper(ReviewMapper.class);

    ReviewDto toDto(Review review);

    Review toEntity(ReviewDto reviewDto);

    List<ReviewDto> toDtoList(List<Review> reviewList);

    List<Review> toEntityList(List<ReviewDto> reviewDtoList);
}
