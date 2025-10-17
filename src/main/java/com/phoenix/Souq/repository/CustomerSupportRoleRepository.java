package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.CustomerSupportRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerSupportRoleRepository extends JpaRepository<CustomerSupportRole, Long> {
    Optional<CustomerSupportRole> findByAuthority(String authority);
}
