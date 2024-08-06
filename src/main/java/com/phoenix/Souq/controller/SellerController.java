package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.SellerDto;
import com.phoenix.Souq.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;

    @Autowired
    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    public List<SellerDto> getAllSellers() {
        return sellerService.getAllSellers();
    }

    public SellerDto getSellerById(Long id) {
        return sellerService.getSellerById(id);
    }

    public SellerDto createSeller(SellerDto sellerDto) {
        return sellerService.createSeller(sellerDto);
    }

    public SellerDto updateSeller(Long id, SellerDto sellerDto) {
        return sellerService.updateSeller(id, sellerDto);
    }

    public void deleteSeller(Long id) {
        sellerService.deleteSeller(id);
    }

    public SellerDto getSellerByEmail(String email) {
        return sellerService.getSellerByEmail(email);
    }

    public SellerDto getSellerByUsername(String username) {
        return sellerService.getSellerByUsername(username);
    }

    public SellerDto getSellerByEmailAndPassword(String email, String password) {
        return sellerService.getSellerByEmailAndPassword(email, password);
    }

    public SellerDto getSellerByUsernameAndPassword(String username, String password) {
        return sellerService.getSellerByUsernameAndPassword(username, password);
    }


}
