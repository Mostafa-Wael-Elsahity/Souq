package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);

    Optional<Product> findById(Long id);

    void deleteById(Long id);

    List<Product> findAll();

    Product save(Product product);

    List<Product> findByNameContaining(String name);

    List<Product> findByCategory(String category);

    List<Product> findByOwner(String owner);

    List<Product> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

}
