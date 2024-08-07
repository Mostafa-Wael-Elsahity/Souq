package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.CustomerSupportDto;
import com.phoenix.Souq.entity.CustomerSupport;
import com.phoenix.Souq.mapper.CustomerSupportMapper;
import com.phoenix.Souq.repository.CustomerSupportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerSupportService {
    private final CustomerSupportRepository customerSupportRepository;

    @Autowired
    public CustomerSupportService(CustomerSupportRepository customerSupportRepository) {
        this.customerSupportRepository = customerSupportRepository;
    }

    public void createCustomerSupport(CustomerSupportDto customerSupportDto) {
        customerSupportRepository.save(CustomerSupportMapper.INSTANCE.toEntity(customerSupportDto));
    }

    public void updateCustomerSupport(Long id, CustomerSupportDto customerSupportDto) {
        CustomerSupport customerSupport = customerSupportRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("CustomerSupport with id " + id + " does not exist"));
        CustomerSupport updatedCustomerSupport = CustomerSupportMapper.INSTANCE.toEntity(customerSupportDto);
        updatedCustomerSupport.setId(customerSupport.getId());
        customerSupportRepository.save(updatedCustomerSupport);
    }

    public void deleteCustomerSupportById(Long id) {
        CustomerSupport customerSupport = customerSupportRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("CustomerSupport with id " + id + " does not exist"));
        customerSupportRepository.delete(customerSupport);
    }

    public CustomerSupportDto getCustomerSupportById(Long id) {
        return CustomerSupportMapper.INSTANCE.toDto(customerSupportRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("CustomerSupport with id " + id + " does not exist")));
    }
}