package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.DeliveryDto;
import com.phoenix.Souq.entity.Delivery;
import com.phoenix.Souq.entity.DeliveryStatus;
import com.phoenix.Souq.exception.DeliveryNotFoundException;
import com.phoenix.Souq.mapper.DeliveryMapper;
import com.phoenix.Souq.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {
    private final DeliveryRepository deliveryRepository;

    @Autowired
    public DeliveryService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    public void updateDeliveryStatus(String trackingNumber, String status) {
        Delivery delivery = deliveryRepository.findByTrackingNumber(trackingNumber);
        if (delivery == null) {
            throw new DeliveryNotFoundException("Delivery with tracking number " + trackingNumber + " not found");
        }
        delivery.setStatus(DeliveryStatus.valueOf(status));
        deliveryRepository.save(delivery);
    }

    public DeliveryDto getDeliveryByTrackingNumber(String trackingNumber) {
        Delivery delivery = deliveryRepository.findByTrackingNumber(trackingNumber);
        if (delivery == null) {
            throw new DeliveryNotFoundException("Delivery with tracking number " + trackingNumber + " not found");
        }
        return DeliveryMapper.INSTANCE.toDto(delivery);
    }

    public DeliveryDto createDelivery(DeliveryDto deliveryDto) {
        Delivery delivery = DeliveryMapper.INSTANCE.toEntity(deliveryDto);
        deliveryRepository.save(delivery);
        return DeliveryMapper.INSTANCE.toDto(delivery);
    }

    public void deleteDeliveryByTrackingNumber(String trackingNumber) {
        deliveryRepository.deleteByTrackingNumber(trackingNumber);
    }
}
