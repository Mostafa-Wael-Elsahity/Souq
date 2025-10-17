package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    Supplier save(Supplier supplier);

    Optional<Supplier> findByUsername(String username);

    Optional<Supplier> findById(Long id);

    void deleteById(Long id);
}
