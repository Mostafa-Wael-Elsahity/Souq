package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.CustomerDto;
import com.phoenix.Souq.entity.Customer;
import com.phoenix.Souq.exception.CustomerNotFoundException;
import com.phoenix.Souq.mapper.CustomerMapper;
import com.phoenix.Souq.repository.CustomerRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public List<CustomerDto> getAllCustomers() {
        return CustomerMapper.INSTANCE.toDtoList(customerRepository.findAll());
    }

    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        Customer customer = CustomerMapper.INSTANCE.toEntity(customerDto);
        customer.setId(id);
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
        Customer customer = customerRepository.findByUsername(username).orElseThrow(() -> new CustomerNotFoundException("Customer not found with username: " + username));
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

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return customerRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Customer not found"));
    }
}
