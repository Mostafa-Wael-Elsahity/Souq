package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.DiscountDto;
import com.phoenix.Souq.service.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/discount")
public class DiscountController {
    private final DiscountService discountService;

    @Autowired
    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @PostMapping
    public ResponseEntity<DiscountDto> createDiscountDto(@RequestBody DiscountDto discountDto) {
        return ResponseEntity.ok(discountService.createDiscount(discountDto));
    }

    @PutMapping("/{discountCode}")
    public ResponseEntity<Void> updateDiscount(@PathVariable String discountCode, @RequestBody DiscountDto discountDto) {
        discountService.updateDiscountByCode(discountCode, discountDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{discountCode}")
    public ResponseEntity<DiscountDto> getDiscountByCode(@PathVariable String discountCode) {
        return ResponseEntity.ok(discountService.getDiscountByCode(discountCode));
    }

    @DeleteMapping("/{discountCode}")
    public ResponseEntity<Void> deleteDiscountByCode(@PathVariable String discountCode) {
        discountService.deleteDiscountByCode(discountCode);
        return ResponseEntity.noContent().build();
    }
}
