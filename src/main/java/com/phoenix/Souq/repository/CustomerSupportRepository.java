package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.CustomerSupport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerSupportRepository extends JpaRepository<CustomerSupport, Long> {
    CustomerSupport save(CustomerSupport customerSupport);

    Optional<CustomerSupport> findById(Long id);

    Optional<CustomerSupport> findByUsername(String username);
}