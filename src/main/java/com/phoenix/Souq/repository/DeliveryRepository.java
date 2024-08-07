package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    Delivery findByTrackingNumber(String trackingNumber);

    void deleteByTrackingNumber(String trackingNumber);
}
