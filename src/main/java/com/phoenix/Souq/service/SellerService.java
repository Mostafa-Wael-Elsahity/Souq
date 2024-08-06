package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.SellerDto;
import com.phoenix.Souq.mapper.SellerMapper;
import com.phoenix.Souq.repository.SellerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    public SellerRepository getSellerRepository() {
        return sellerRepository;
    }

    public void deleteSeller(Long id) {
        sellerRepository.deleteById(id);
    }

    public List<SellerDto> getAllSellers() {
        return SellerMapper.INSTANCE.toDtoList(sellerRepository.findAll());
    }

    public SellerDto updateSeller(Long id, SellerDto sellerDto) {
        SellerDto sellerDto1 = SellerMapper.INSTANCE.toSellerDto(sellerRepository.findById(id).get());
        sellerDto1.setEmail(sellerDto.getEmail());
        sellerDto1.setUsername(sellerDto.getUsername());
        sellerDto1.setPassword(sellerDto.getPassword());
        sellerDto1.setPhoneNumber(sellerDto.getPhoneNumber());
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.save(SellerMapper.INSTANCE.toSeller(sellerDto1)));
    }

    public SellerDto createSeller(SellerDto sellerDto) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.save(SellerMapper.INSTANCE.toSeller(sellerDto)));
    }

    public SellerDto getSellerById(Long id) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.findById(id).get());
    }

    public SellerDto getSellerByEmail(String email) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.findByEmail(email));
    }

    public SellerDto getSellerByUsername(String username) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.findByUsername(username));
    }

    public SellerDto getSellerByEmailAndPassword(String email, String password) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.findByEmailAndPassword(email, password));
    }

    public SellerDto getSellerByUsernameAndPassword(String username, String password) {
        return SellerMapper.INSTANCE.toSellerDto(sellerRepository.findByUsernameAndPassword(username, password));
    }
}
