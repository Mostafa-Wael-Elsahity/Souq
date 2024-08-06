package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Customer findByEmail(String email);

    Customer findByUsername(String username);

    Customer findByEmailAndPassword(String email, String password);

    Customer findByUsernameAndPassword(String username, String password);

    Customer findByEmailAndPhoneNumber(String email, String phoneNumber);

    Customer findByUsernameAndPhoneNumber(String username, String phoneNumber);

    Customer findByPhoneNumber(String phoneNumber);
}
