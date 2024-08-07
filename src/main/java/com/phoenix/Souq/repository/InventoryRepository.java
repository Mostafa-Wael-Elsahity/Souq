package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

    Optional<Inventory> findById(Long id);

    List<Inventory> findByQuantity(Integer quantity);

    List<Inventory> findByPrice(Double price);

    Inventory findByProductIdAndQuantity(Integer productId, Integer quantity);

    Inventory findByProductIdAndPrice(Integer productId, Double price);

    Inventory findByQuantityAndPrice(Integer quantity, Double price);

    Inventory findByProductIdAndQuantityAndPrice(Integer productId, Integer quantity, Double price);
}
