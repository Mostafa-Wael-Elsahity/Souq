package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.SupplierRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierRoleRepository extends JpaRepository<SupplierRole, Long> {
    Optional<SupplierRole> findByAuthority(String authority);
}
