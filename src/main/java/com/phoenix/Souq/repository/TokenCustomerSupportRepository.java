package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.TokenCustomerSupport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenCustomerSupportRepository extends JpaRepository<TokenCustomerSupport, Long> {
    boolean existsByToken(String token);

    boolean existsByCustomerSupportId(Long customerSupportId);

    void deleteByToken(String token);

    Optional<TokenCustomerSupport> findByToken(String token);

    Optional<TokenCustomerSupport> findIdByToken(String token);

    Optional<TokenCustomerSupport> findByCustomerSupportId(Long id);
}
