package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.TokenCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenCustomerRepository extends JpaRepository<TokenCustomer, Long> {
    boolean existsByToken(String token);

    boolean existsByCustomerId(Long customerId);

    void deleteByToken(String token);

    Optional<TokenCustomer> findByToken(String token);

    Optional<TokenCustomer> findIdByToken(String token);

    Optional<TokenCustomer> findByCustomerId(Long id);
}
