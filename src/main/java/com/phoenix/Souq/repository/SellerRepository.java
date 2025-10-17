package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(String email);

    Optional<Seller> findByUsername(String username);

    Seller findByEmailAndPassword(String email, String password);

    Seller findByUsernameAndPassword(String username, String password);

    Seller findByEmailAndPhoneNumber(String email, String phoneNumber);

    Seller findByUsernameAndPhoneNumber(String username, String phoneNumber);

    Seller findByPhoneNumber(String phoneNumber);

}
