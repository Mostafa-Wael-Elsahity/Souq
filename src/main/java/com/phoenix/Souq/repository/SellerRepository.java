package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(String email);

    Seller findByUsername(String username);

    Seller findByEmailAndPassword(String email, String password);

    Seller findByUsernameAndPassword(String username, String password);

    Seller findByEmailAndPhoneNumber(String email, String phoneNumber);

    Seller findByUsernameAndPhoneNumber(String username, String phoneNumber);

    Seller findByPhoneNumber(String phoneNumber);

}
