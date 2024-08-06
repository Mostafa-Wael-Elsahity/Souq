package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.CustomerDto;
import com.phoenix.Souq.entity.Customer;
import com.phoenix.Souq.exception.CustomerNotFoundException;
import com.phoenix.Souq.mapper.CustomerMapper;
import com.phoenix.Souq.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerRepository getCustomerRepository() {
        return customerRepository;
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public List<CustomerDto> getAllCustomers() {
        return CustomerMapper.INSTANCE.toDtoList(customerRepository.findAll());
    }

    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));

        customer.setEmail(customerDto.getEmail());
        customer.setUsername(customerDto.getUsername());
        customer.setPassword(customerDto.getPassword());
        customer.setPhoneNumber(customerDto.getPhoneNumber());

        return CustomerMapper.INSTANCE.toDto(customerRepository.save(customer));
    }

    public CustomerDto createCustomer(CustomerDto customerDto) {
        Customer customer = CustomerMapper.INSTANCE.toEntity(customerDto);
        return CustomerMapper.INSTANCE.toDto(customerRepository.save(customer));
    }

    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));
        return CustomerMapper.INSTANCE.toDto(customer);
    }

    public CustomerDto getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email);
        return CustomerMapper.INSTANCE.toDto(customer);
    }

    public CustomerDto getCustomerByUsername(String username) {
        Customer customer = customerRepository.findByUsername(username);
        return CustomerMapper.INSTANCE.toDto(customer);
    }

    public CustomerDto getCustomerByEmailAndPassword(String email, String password) {
        Customer customer = customerRepository.findByEmailAndPassword(email, password);
        return CustomerMapper.INSTANCE.toDto(customer);
    }

    public CustomerDto getCustomerByUsernameAndPassword(String username, String password) {
        Customer customer = customerRepository.findByUsernameAndPassword(username, password);
        return CustomerMapper.INSTANCE.toDto(customer);
    }


}
