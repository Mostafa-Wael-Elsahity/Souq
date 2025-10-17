package com.phoenix.Souq.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Qualifier("delegatingUserDetailsService")
public class DelegatingUserDetailsService implements UserDetailsService {

    private final UserDetailsService adminService;
    private final UserDetailsService customerService;
    private final UserDetailsService customerSupportService;
    private final UserDetailsService sellerService;
    private final UserDetailsService supplierService;

    @Autowired
    public DelegatingUserDetailsService(
            @Qualifier("adminService") UserDetailsService adminService,
            @Qualifier("customerService") UserDetailsService customerService,
            @Qualifier("customerSupportService") UserDetailsService customerSupportService,
            @Qualifier("sellerService") UserDetailsService sellerService,
            @Qualifier("supplierService") UserDetailsService supplierService) {
        this.adminService = adminService;
        this.customerService = customerService;
        this.customerSupportService = customerSupportService;
        this.sellerService = sellerService;
        this.supplierService = supplierService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Logic to determine which service to delegate to based on the username or other criteria
        if (username.startsWith("admin")) {
            return adminService.loadUserByUsername(username);
        } else if (username.startsWith("customer")) {
            return customerService.loadUserByUsername(username);
        } else if (username.startsWith("support")) {
            return customerSupportService.loadUserByUsername(username);
        } else if (username.startsWith("seller")) {
            return sellerService.loadUserByUsername(username);
        } else if (username.startsWith("supplier")) {
            return supplierService.loadUserByUsername(username);
        } else {
            throw new UsernameNotFoundException("User not found: " + username);
        }
    }
}