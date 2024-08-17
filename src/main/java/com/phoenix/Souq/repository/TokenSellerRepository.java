package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.TokenSeller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenSellerRepository extends JpaRepository<TokenSeller, Long> {
    boolean existsByToken(String token);

    boolean existsBySellerId(Long sellerId);

    void deleteByToken(String token);

    Optional<TokenSeller> findByToken(String token);

    Optional<TokenSeller> findIdByToken(String token);

    Optional<TokenSeller> findBySellerId(Long id);
}
