package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.CartDto;
import com.phoenix.Souq.mapper.CartMapper;
import com.phoenix.Souq.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {
    private final CartRepository cartRepository;

    @Autowired
    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public CartDto getCartById(Long id) {
        return CartMapper.INSTANCE.toDto(cartRepository.findById(id).get());
    }

    public CartDto saveCart(CartDto cartDto) {
        return CartMapper.INSTANCE.toDto(cartRepository.save(CartMapper.INSTANCE.toEntity(cartDto)));
    }

    public void deleteCart(Long id) {
        cartRepository.deleteById(id);
    }

    public CartDto updateCart(CartDto cartDto) {
        return CartMapper.INSTANCE.toDto(cartRepository.save(CartMapper.INSTANCE.toEntity(cartDto)));
    }


}
