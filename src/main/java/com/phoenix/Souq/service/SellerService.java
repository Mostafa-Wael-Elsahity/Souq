package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.SellerDto;
import com.phoenix.Souq.entity.Seller;
import com.phoenix.Souq.mapper.SellerMapper;
import com.phoenix.Souq.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService implements UserDetailsService {

    private final SellerRepository sellerRepository;

    @Autowired
    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public List<SellerDto> getAllSellers() {
        return SellerMapper.INSTANCE.toDtoList(sellerRepository.findAll());
    }

    public SellerDto getSellerById(Long id) {
        return SellerMapper.INSTANCE.toDto(sellerRepository.findById(id).orElseThrow(() -> new IllegalStateException("Seller with id " + id + " does not exist")));
    }

    public SellerDto createSeller(SellerDto sellerDto) {
        Seller seller = SellerMapper.INSTANCE.toSeller(sellerDto);
        seller = sellerRepository.save(seller);
        return SellerMapper.INSTANCE.toDto(seller);
    }

    public SellerDto updateSeller(Long id, SellerDto sellerDto) {
        Seller seller = SellerMapper.INSTANCE.toSeller(sellerDto);
        seller.setId(id);
        seller = sellerRepository.save(seller);
        return SellerMapper.INSTANCE.toDto(seller);
    }

    public void deleteSeller(Long id) {
        sellerRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return sellerRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Seller with username " + username + " not found"));
    }
}