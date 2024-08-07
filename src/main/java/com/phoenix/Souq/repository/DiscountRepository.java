package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DiscountRepository extends JpaRepository<Discount, Long> {
    Optional<Discount> findByDiscountCode(String discountCode);

    Optional<List<Discount>> findByDiscountType(String discountType);

    Discount save(Discount discount);

    void deleteByDiscountCode(String discountCode);

    Discount findByPercentage(Integer percentage);

    Discount findByAmount(Integer amount);

    Discount findByStartDate(LocalDateTime startDate);

    Discount findByEndDate(LocalDateTime endDate);
}