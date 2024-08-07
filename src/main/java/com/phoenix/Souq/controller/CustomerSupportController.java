package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.CustomerSupportDto;
import com.phoenix.Souq.service.CustomerSupportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer-support")
public class CustomerSupportController {
    private final CustomerSupportService customerSupportService;

    @Autowired
    public CustomerSupportController(CustomerSupportService customerSupportService) {
        this.customerSupportService = customerSupportService;
    }

    @PostMapping
    public ResponseEntity<Void> createCustomerSupport(@RequestBody CustomerSupportDto customerSupportDto) {
        customerSupportService.createCustomerSupport(customerSupportDto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> updateCustomerSupport(Long id, @RequestBody CustomerSupportDto customerSupportDto) {
        customerSupportService.updateCustomerSupport(id, customerSupportDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerSupport(@PathVariable Long id) {
        customerSupportService.deleteCustomerSupportById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerSupportDto> getCustomerSupport(@PathVariable Long id) {
        CustomerSupportDto customerSupport = customerSupportService.getCustomerSupportById(id);
        return ResponseEntity.ok(customerSupport);
    }


}
