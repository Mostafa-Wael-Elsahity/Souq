package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.SellerRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SellerRoleRepository extends JpaRepository<SellerRole, Long> {
    Optional<SellerRole> findByAuthority(String authority);
}
