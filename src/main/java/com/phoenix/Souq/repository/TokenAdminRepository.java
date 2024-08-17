package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.TokenAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenAdminRepository extends JpaRepository<TokenAdmin, Long> {

    boolean existsByToken(String token);

    boolean existsByAdminId(Long adminId);

    void deleteByToken(String token);

    Optional<TokenAdmin> findByToken(String token);

    Optional<TokenAdmin> findIdByToken(String token);


    Optional<TokenAdmin> findByAdminId(Long id);
}
