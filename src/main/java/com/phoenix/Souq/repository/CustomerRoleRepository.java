package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.CustomerRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRoleRepository extends JpaRepository<CustomerRole, Long> {
    Optional<CustomerRole> findByAuthority(String authority);
}
