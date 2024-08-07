package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.DiscountDto;
import com.phoenix.Souq.entity.Discount;
import com.phoenix.Souq.exception.DiscountNotFoundException;
import com.phoenix.Souq.mapper.DiscountMapper;
import com.phoenix.Souq.repository.DiscountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscountService {
    private final DiscountRepository discountRepository;

    @Autowired
    public DiscountService(DiscountRepository discountRepository) {
        this.discountRepository = discountRepository;
    }

    public DiscountDto getDiscountByCode(String discountCode) {
        return DiscountMapper.INSTANCE.toDto(discountRepository.findByDiscountCode(discountCode).orElseThrow(() -> new DiscountNotFoundException("Discount with code " + discountCode + " not found")));
    }

    public List<DiscountDto> getDiscountByType(String discountType) {
        return DiscountMapper.INSTANCE.toDtoList(discountRepository.findByDiscountType(discountType).orElseThrow(() -> new DiscountNotFoundException("Discount with type " + discountType + " not found")));
    }

    public DiscountDto createDiscount(DiscountDto discountDto) {
        return DiscountMapper.INSTANCE.toDto(discountRepository.save(DiscountMapper.INSTANCE.toEntity(discountDto)));
    }

    public void deleteDiscountByCode(String discountCode) {
        discountRepository.deleteByDiscountCode(discountCode);
    }

    public void updateDiscountByCode(String discountCode, DiscountDto discountDto) {
        Discount discount = discountRepository.findByDiscountCode(discountCode).orElseThrow(() -> new DiscountNotFoundException("Discount with code " + discountCode + " not found"));
        Discount updatedDiscount = DiscountMapper.INSTANCE.toEntity(discountDto);
        updatedDiscount.setId(discount.getId());
        discountRepository.save(updatedDiscount);
    }
}
