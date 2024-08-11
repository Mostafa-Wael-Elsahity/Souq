package com.phoenix.Souq;

import com.phoenix.Souq.entity.*;
import com.phoenix.Souq.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication(scanBasePackages = "com.phoenix.Souq")
public class SouqApplication {

    public static void main(String[] args) {
        SpringApplication.run(SouqApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(
            AdminRoleRepository adminRoleRepository,
            CustomerRoleRepository customerRoleRepository,
            CustomerSupportRoleRepository customerSupportRoleRepository,
            SellerRoleRepository sellerRoleRepository,
            SupplierRoleRepository supplierRoleRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            setAdminRole(adminRoleRepository);
            setCustomerRole(customerRoleRepository);
            setCustomerSupportRole(customerSupportRoleRepository);
            setSellerRole(sellerRoleRepository);
            setSupplierRole(supplierRoleRepository);
        };
    }

    private void setSupplierRole(SupplierRoleRepository supplierRoleRepository) {
        if (supplierRoleRepository.findByAuthority("ROLE_SUPPLIER").isEmpty()) {
            SupplierRole supplierRole = new SupplierRole();
            supplierRole.setAuthority("ROLE_SUPPLIER");
            supplierRoleRepository.save(supplierRole);
        }

    }

    private void setSellerRole(SellerRoleRepository sellerRoleRepository) {
        if (sellerRoleRepository.findByAuthority("ROLE_SELLER").isEmpty()) {
            SellerRole sellerRole = new SellerRole();
            sellerRole.setAuthority("ROLE_SELLER");
            sellerRoleRepository.save(sellerRole);
        }

    }

    private void setCustomerSupportRole(CustomerSupportRoleRepository customerSupportRoleRepository) {
        if (customerSupportRoleRepository.findByAuthority("ROLE_CUSTOMER_SUPPORT").isEmpty()) {
            CustomerSupportRole customerSupportRole = new CustomerSupportRole();
            customerSupportRole.setAuthority("ROLE_CUSTOMER_SUPPORT");
            customerSupportRoleRepository.save(customerSupportRole);
        }
    }

    private void setCustomerRole(CustomerRoleRepository customerRoleRepository) {
        if (customerRoleRepository.findByAuthority("ROLE_CUSTOMER").isEmpty()) {
            CustomerRole customerRole = new CustomerRole();
            customerRole.setAuthority("ROLE_CUSTOMER");
            customerRoleRepository.save(customerRole);
        }
    }

    private void setAdminRole(AdminRoleRepository adminRoleRepository) {
        if (adminRoleRepository.findByAuthority("ROLE_ADMIN").isEmpty()) {
            AdminRole adminRole = new AdminRole();
            adminRole.setAuthority("ROLE_ADMIN");
            adminRoleRepository.save(adminRole);
        }
    }


}
