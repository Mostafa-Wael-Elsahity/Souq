package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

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

    List<Product> findByPriceBetween(Double min, Double max);

    List<Product> findByStockQuantityBetween(Integer min, Integer max);

    List<Product> findByCreatedAtBetween(String start, String end);

    List<Product> findByUpdatedAtBetween(String start, String end);

    List<Product> findByCategoryAndOwner(String category, String owner);

    List<Product> findByCategoryAndPriceBetween(String category, Double min, Double max);

    List<Product> findByCategoryAndStockQuantityBetween(String category, Integer min, Integer max);

    List<Product> findByCategoryAndCreatedAtBetween(String category, String start, String end);

    List<Product> findByCategoryAndUpdatedAtBetween(String category, String start, String end);

    List<Product> findByCategoryAndOwnerAndPriceBetween(String category, String owner, Double min, Double max);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetween(String category, String owner, Integer min, Integer max);

    List<Product> findByCategoryAndOwnerAndCreatedAtBetween(String category, String owner, String start, String end);

    List<Product> findByCategoryAndOwnerAndUpdatedAtBetween(String category, String owner, String start, String end);

    List<Product> findByOwnerAndPriceBetween(String owner, Double min, Double max);

    List<Product> findByOwnerAndStockQuantityBetween(String owner, Integer min, Integer max);

    List<Product> findByOwnerAndCreatedAtBetween(String owner, String start, String end);

    List<Product> findByOwnerAndUpdatedAtBetween(String owner, String start, String end);

    List<Product> findByOwnerAndCategoryAndPriceBetween(String owner, String category, Double min, Double max);

    List<Product> findByOwnerAndCategoryAndStockQuantityBetween(String owner, String category, Integer min, Integer max);

    List<Product> findByOwnerAndCategoryAndCreatedAtBetween(String owner, String category, String start, String end);

    List<Product> findByOwnerAndCategoryAndUpdatedAtBetween(String owner, String category, String start, String end);

    List<Product> findByPriceBetweenAndStockQuantityBetween(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock);

    List<Product> findByPriceBetweenAndCreatedAtBetween(Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByPriceBetweenAndUpdatedAtBetween(Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByPriceBetweenAndCategory(Double minPrice, Double maxPrice, String category);

    List<Product> findByPriceBetweenAndOwner(Double minPrice, Double maxPrice, String owner);

    List<Product> findByPriceBetweenAndCategoryAndOwner(Double minPrice, Double maxPrice, String category, String owner);

    List<Product> findByStockQuantityBetweenAndCreatedAtBetween(Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByStockQuantityBetweenAndUpdatedAtBetween(Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByStockQuantityBetweenAndCategory(Integer minStock, Integer maxStock, String category);

    List<Product> findByStockQuantityBetweenAndOwner(Integer minStock, Integer maxStock, String owner);

    List<Product> findByStockQuantityBetweenAndCategoryAndOwner(Integer minStock, Integer maxStock, String category, String owner);

    List<Product> findByCreatedAtBetweenAndUpdatedAtBetween(String start, String end, String start2, String end2);

    List<Product> findByCreatedAtBetweenAndCategory(String start, String end, String category);

    List<Product> findByCreatedAtBetweenAndOwner(String start, String end, String owner);

    List<Product> findByCreatedAtBetweenAndCategoryAndOwner(String start, String end, String category, String owner);

    List<Product> findByUpdatedAtBetweenAndCategory(String start, String end, String category);

    List<Product> findByUpdatedAtBetweenAndOwner(String start, String end, String owner);

    List<Product> findByUpdatedAtBetweenAndCategoryAndOwner(String start, String end, String category, String owner);

    List<Product> findByCategoryAndPriceBetweenAndStockQuantityBetween(String category, Double minPrice, Double maxPrice, Integer minStock, Integer maxStock);

    List<Product> findByCategoryAndPriceBetweenAndCreatedAtBetween(String category, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByCategoryAndPriceBetweenAndUpdatedAtBetween(String category, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByCategoryAndPriceBetweenAndOwner(String category, Double minPrice, Double maxPrice, String owner);

    List<Product> findByCategoryAndPriceBetweenAndCategoryAndOwner(String category, Double minPrice, Double maxPrice, String category2, String owner);

    List<Product> findByCategoryAndStockQuantityBetweenAndCreatedAtBetween(String category, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByCategoryAndStockQuantityBetweenAndUpdatedAtBetween(String category, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByCategoryAndStockQuantityBetweenAndOwner(String category, Integer minStock, Integer maxStock, String owner);

    List<Product> findByCategoryAndStockQuantityBetweenAndCategoryAndOwner(String category, Integer minStock, Integer maxStock, String category2, String owner);

    List<Product> findByCategoryAndCreatedAtBetweenAndUpdatedAtBetween(String category, String start, String end, String start2, String end2);

    List<Product> findByCategoryAndCreatedAtBetweenAndOwner(String category, String start, String end, String owner);

    List<Product> findByCategoryAndCreatedAtBetweenAndCategoryAndOwner(String category, String start, String end, String category2, String owner);

    List<Product> findByCategoryAndUpdatedAtBetweenAndOwner(String category, String start, String end, String owner);

    List<Product> findByCategoryAndUpdatedAtBetweenAndCategoryAndOwner(String category, String start, String end, String category2, String owner);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndStockQuantityBetween(String category, String owner, Double minPrice, Double maxPrice, Integer minStock, Integer maxStock);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndCreatedAtBetween(String category, String owner, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndUpdatedAtBetween(String category, String owner, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndCategory(String category, String owner, Double minPrice, Double maxPrice, String category2);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndOwner(String category, String owner, Double minPrice, Double maxPrice, String owner2);

    List<Product> findByCategoryAndOwnerAndPriceBetweenAndCategoryAndOwner(String category, String owner, Double minPrice, Double maxPrice, String category2, String owner2);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetweenAndCreatedAtBetween(String category, String owner, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetweenAndUpdatedAtBetween(String category, String owner, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetweenAndCategory(String category, String owner, Integer minStock, Integer maxStock, String category2);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetweenAndOwner(String category, String owner, Integer minStock, Integer maxStock, String owner2);

    List<Product> findByCategoryAndOwnerAndStockQuantityBetweenAndCategoryAndOwner(String category, String owner, Integer minStock, Integer maxStock, String category2, String owner2);

    List<Product> findByCategoryAndOwnerAndCreatedAtBetweenAndUpdatedAtBetween(String category, String owner, String start, String end, String start2, String end2);

    List<Product> findByCategoryAndOwnerAndCreatedAtBetweenAndCategory(String category, String owner, String start, String end, String category2);

    List<Product> findByCategoryAndOwnerAndCreatedAtBetweenAndOwner(String category, String owner, String start, String end, String owner2);

    List<Product> findByCategoryAndOwnerAndCreatedAtBetweenAndCategoryAndOwner(String category, String owner, String start, String end, String category2, String owner2);

    List<Product> findByCategoryAndOwnerAndUpdatedAtBetweenAndCategory(String category, String owner, String start, String end, String category2);

    List<Product> findByCategoryAndOwnerAndUpdatedAtBetweenAndOwner(String category, String owner, String start, String end, String owner2);

    List<Product> findByCategoryAndOwnerAndUpdatedAtBetweenAndCategoryAndOwner(String category, String owner, String start, String end, String category2, String owner2);

    List<Product> findByOwnerAndPriceBetweenAndStockQuantityBetween(String owner, Double minPrice, Double maxPrice, Integer minStock, Integer maxStock);

    List<Product> findByOwnerAndPriceBetweenAndCreatedAtBetween(String owner, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByOwnerAndPriceBetweenAndUpdatedAtBetween(String owner, Double minPrice, Double maxPrice, String start, String end);

    List<Product> findByOwnerAndPriceBetweenAndCategory(String owner, Double minPrice, Double maxPrice, String category);

    List<Product> findByOwnerAndPriceBetweenAndOwner(String owner, Double minPrice, Double maxPrice, String owner2);

    List<Product> findByOwnerAndPriceBetweenAndCategoryAndOwner(String owner, Double minPrice, Double maxPrice, String category, String owner2);

    List<Product> findByOwnerAndStockQuantityBetweenAndCreatedAtBetween(String owner, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByOwnerAndStockQuantityBetweenAndUpdatedAtBetween(String owner, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByOwnerAndStockQuantityBetweenAndCategory(String owner, Integer minStock, Integer maxStock, String category);

    List<Product> findByOwnerAndStockQuantityBetweenAndOwner(String owner, Integer minStock, Integer maxStock, String owner2);

    List<Product> findByOwnerAndStockQuantityBetweenAndCategoryAndOwner(String owner, Integer minStock, Integer maxStock, String category, String owner2);

    List<Product> findByOwnerAndCreatedAtBetweenAndUpdatedAtBetween(String owner, String start, String end, String start2, String end2);

    List<Product> findByOwnerAndCreatedAtBetweenAndCategory(String owner, String start, String end, String category);

    List<Product> findByOwnerAndCreatedAtBetweenAndOwner(String owner, String start, String end, String owner2);

    List<Product> findByOwnerAndCreatedAtBetweenAndCategoryAndOwner(String owner, String start, String end, String category, String owner2);

    List<Product> findByOwnerAndUpdatedAtBetweenAndCategory(String owner, String start, String end, String category);

    List<Product> findByOwnerAndUpdatedAtBetweenAndOwner(String owner, String start, String end, String owner2);

    List<Product> findByOwnerAndUpdatedAtBetweenAndCategoryAndOwner(String owner, String start, String end, String category, String owner2);

    List<Product> findByPriceBetweenAndStockQuantityBetweenAndCreatedAtBetween(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByPriceBetweenAndStockQuantityBetweenAndUpdatedAtBetween(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock, String start, String end);

    List<Product> findByPriceBetweenAndStockQuantityBetweenAndCategory(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock, String category);

    List<Product> findByPriceBetweenAndStockQuantityBetweenAndOwner(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock, String owner);

    List<Product> findByPriceBetweenAndStockQuantityBetweenAndCategoryAndOwner(Double minPrice, Double maxPrice, Integer minStock, Integer maxStock, String category, String owner);

    List<Product> findByPriceBetweenAndCreatedAtBetweenAndUpdatedAtBetween(Double minPrice, Double maxPrice, String start, String end, String start2, String end2);

    List<Product> findByPriceBetweenAndCreatedAtBetweenAndCategory(Double minPrice, Double maxPrice, String start, String end, String category);

    List<Product> findByPriceBetweenAndCreatedAtBetweenAndOwner(Double minPrice, Double maxPrice, String start, String end, String owner);

    List<Product> findByPriceBetweenAndCreatedAtBetweenAndCategoryAndOwner(Double minPrice, Double maxPrice, String start, String end, String category, String owner);

    List<Product> findByPriceBetweenAndUpdatedAtBetweenAndCategory(Double minPrice, Double maxPrice, String start, String end, String category);

    List<Product> findByPriceBetweenAndUpdatedAtBetweenAndOwner(Double minPrice, Double maxPrice, String start, String end, String owner);

    List<Product> findByPriceBetweenAndUpdatedAtBetweenAndCategoryAndOwner(Double minPrice, Double maxPrice, String start, String end, String category, String owner);

}
