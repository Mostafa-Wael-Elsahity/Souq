package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.*;
import com.phoenix.Souq.entity.*;
import com.phoenix.Souq.mapper.*;
import com.phoenix.Souq.repository.*;
import com.phoenix.Souq.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class AuthenticationService {
    private final AdminRepository adminRepository;
    private final AdminRoleRepository adminRoleRepository;
    private final CustomerRepository customerRepository;
    private final CustomerRoleRepository customerRoleRepository;
    private final SellerRepository sellerRepository;
    private final SellerRoleRepository sellerRoleRepository;
    private final CustomerSupportRepository customerSupportRepository;
    private final CustomerSupportRoleRepository customerSupportRoleRepository;
    private final SupplierRepository supplierRepository;
    private final SupplierRoleRepository supplierRoleRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private TokenUtil tokenUtil;

    @Autowired
    public AuthenticationService(AdminRepository adminRepository, AdminRoleRepository adminRoleRepository, CustomerRepository customerRepository, CustomerRoleRepository customerRoleRepository, SellerRepository sellerRepository, SellerRoleRepository sellerRoleRepository, CustomerSupportRepository customerSupportRepository, CustomerSupportRoleRepository customerSupportRoleRepository, SupplierRepository supplierRepository, SupplierRoleRepository supplierRoleRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.adminRoleRepository = adminRoleRepository;
        this.customerRepository = customerRepository;
        this.customerRoleRepository = customerRoleRepository;
        this.sellerRepository = sellerRepository;
        this.sellerRoleRepository = sellerRoleRepository;
        this.customerSupportRepository = customerSupportRepository;
        this.customerSupportRoleRepository = customerSupportRoleRepository;
        this.supplierRepository = supplierRepository;
        this.supplierRoleRepository = supplierRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public RegistrationAdminDto registerAdmin(RegistrationAdminDto registrationAdminDto) {
        registrationAdminDto.setPassword(passwordEncoder.encode(registrationAdminDto.getPassword()));
        AdminRole adminRole = adminRoleRepository.findByAuthority("ROLE_ADMIN").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<AdminRole> authorities = new HashSet<>();
        authorities.add(adminRole);
        Admin admin = RegistrationAdminMapper.INSTANCE.toEntity(registrationAdminDto);
        admin.setAuthorities(authorities);
        adminRepository.save(admin);
        return RegistrationAdminMapper.INSTANCE.toDto(admin);
    }

    public LoginResponseAdminDto loginAdmin(LoginRequestAdminDto loginRequestAdminDto) {
        try {
            Admin admin = adminRepository.findByUsername(loginRequestAdminDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
            if (passwordEncoder.matches(loginRequestAdminDto.getPassword(), admin.getPassword())) {
                AdminDto adminDto = AdminMapper.INSTANCE.toDto(admin);
                String token = tokenUtil.generateJwt(adminDto.getUsername(), "admin", 3600);
                tokenUtil.saveToken(token, admin);
                return new LoginResponseAdminDto(adminDto, token);
            } else {
                throw new RuntimeException("Invalid password");
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username");
        }
    }

    public RegistrationCustomerDto registerCustomer(RegistrationCustomerDto registrationCustomerDto) {
        registrationCustomerDto.setPassword(passwordEncoder.encode(registrationCustomerDto.getPassword()));
        CustomerRole customerRole = customerRoleRepository.findByAuthority("ROLE_CUSTOMER").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<CustomerRole> authorities = new HashSet<>();
        authorities.add(customerRole);
        Customer customer = RegistrationCustomerMapper.INSTANCE.toEntity(registrationCustomerDto);
        customer.setAuthorities(authorities);
        customerRepository.save(customer);
        return RegistrationCustomerMapper.INSTANCE.toDto(customer);
    }

    public LoginResponseCustomerDto loginCustomer(LoginRequestCustomerDto loginRequestCustomerDto) {
        try {
            Customer customer = customerRepository.findByUsername(loginRequestCustomerDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
            if (passwordEncoder.matches(loginRequestCustomerDto.getPassword(), customer.getPassword())) {
                String token = tokenUtil.generateJwt(customer.getUsername(), "customer", 3600);
                tokenUtil.saveToken(token, customer);
                return new LoginResponseCustomerDto(CustomerMapper.INSTANCE.toDto(customer), token);
            } else {
                throw new RuntimeException("Invalid password");
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username");
        }
    }

    public RegistrationCustomerSupportDto registerCustomerSupport(RegistrationCustomerSupportDto registrationCustomerSupportDto) {
        registrationCustomerSupportDto.setPassword(passwordEncoder.encode(registrationCustomerSupportDto.getPassword()));
        CustomerSupportRole customerSupportRole = customerSupportRoleRepository.findByAuthority("ROLE_CUSTOMER_SUPPORT").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<CustomerSupportRole> authorities = new HashSet<>();
        authorities.add(customerSupportRole);
        CustomerSupport customerSupport = RegistrationCustomerSupportMapper.INSTANCE.toEntity(registrationCustomerSupportDto);
        customerSupport.setAuthorities(authorities);
        customerSupportRepository.save(customerSupport);
        return RegistrationCustomerSupportMapper.INSTANCE.toDto(customerSupport);
    }

    public LoginResponseCustomerSupportDto loginCustomerSupport(LoginRequestCustomerSupportDto loginRequestCustomerSupportDto) {
        try {
            CustomerSupport customerSupport = customerSupportRepository.findByUsername(loginRequestCustomerSupportDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
            if (passwordEncoder.matches(loginRequestCustomerSupportDto.getPassword(), customerSupport.getPassword())) {
                String token = tokenUtil.generateJwt(customerSupport.getUsername(), "customerSupport", 3600);
                tokenUtil.saveToken(token, customerSupport);
                return new LoginResponseCustomerSupportDto(CustomerSupportMapper.INSTANCE.toDto(customerSupport), token);
            } else {
                throw new RuntimeException("Invalid password");
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username");
        }
    }

    public RegistrationSupplierDto registerSupplier(RegistrationSupplierDto registrationSupplierDto) {
        registrationSupplierDto.setPassword(passwordEncoder.encode(registrationSupplierDto.getPassword()));
        SupplierRole supplierRole = supplierRoleRepository.findByAuthority("ROLE_SUPPLIER").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<SupplierRole> authorities = new HashSet<>();
        authorities.add(supplierRole);
        Supplier supplier = RegistrationSupplierMapper.INSTANCE.toEntity(registrationSupplierDto);
        supplier.setAuthorities(authorities);
        supplierRepository.save(supplier);
        return RegistrationSupplierMapper.INSTANCE.toDto(supplier);
    }

    public LoginResponseSupplierDto loginSupplier(LoginRequestSupplierDto loginRequestSupplierDto) {
        try {
            Supplier supplier = supplierRepository.findByUsername(loginRequestSupplierDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
            if (passwordEncoder.matches(loginRequestSupplierDto.getPassword(), supplier.getPassword())) {
                String token = tokenUtil.generateJwt(supplier.getUsername(), "supplier", 3600);
                tokenUtil.saveToken(token, supplier);
                return new LoginResponseSupplierDto(SupplierMapper.INSTANCE.toDto(supplier), token);
            } else {
                throw new RuntimeException("Invalid password");
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username");
        }
    }

    public RegistrationSellerDto registerSeller(RegistrationSellerDto registrationSellerDto) {
        registrationSellerDto.setPassword(passwordEncoder.encode(registrationSellerDto.getPassword()));
        SellerRole sellerRole = sellerRoleRepository.findByAuthority("ROLE_SELLER").orElseThrow(() -> new RuntimeException("Role not found"));
        Set<SellerRole> authorities = new HashSet<>();
        authorities.add(sellerRole);
        Seller seller = RegistrationSellerMapper.INSTANCE.toEntity(registrationSellerDto);
        seller.setAuthorities(authorities);
        sellerRepository.save(seller);
        return RegistrationSellerMapper.INSTANCE.toDto(seller);
    }

    public LoginResponseSellerDto loginSeller(LoginRequestSellerDto loginRequestSellerDto) {
        try {
            Seller seller = sellerRepository.findByUsername(loginRequestSellerDto.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
            if (passwordEncoder.matches(loginRequestSellerDto.getPassword(), seller.getPassword())) {
                String token = tokenUtil.generateJwt(seller.getUsername(), "seller", 3600);
                tokenUtil.saveToken(token, seller);
                return new LoginResponseSellerDto(SellerMapper.INSTANCE.toDto(seller), token);
            } else {
                throw new RuntimeException("Invalid password");
            }
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid username");
        }
    }

    public void logout(String token) {
        tokenUtil.deleteJwt(token);
        SecurityContextHolder.clearContext();
    }

    public void logoutAdmin(String token) {
        logout(token);
    }

    public void logoutCustomer(String token) {
        logout(token);
    }

    public void logoutSeller(String token) {
        logout(token);
    }

    public void logoutCustomerSupport(String token) {
        logout(token);
    }

    public void logoutSupplier(String token) {
        logout(token);
    }
}