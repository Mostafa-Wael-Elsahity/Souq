package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.TokenSupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenSupplierRepository extends JpaRepository<TokenSupplier, Long> {
    boolean existsByToken(String token);

    boolean existsBySupplierId(Long supplierId);

    void deleteByToken(String token);

    Optional<TokenSupplier> findByToken(String token);

    Optional<TokenSupplier> findIdByToken(String token);

    Optional<TokenSupplier> findBySupplierId(Long id);
}
