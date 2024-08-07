package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.DeliveryDto;
import com.phoenix.Souq.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    private final DeliveryService deliveryService;

    @Autowired
    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PutMapping("/trackingNumber")
    public ResponseEntity<Void> updateDeliveryStatus(@PathVariable String trackingNumber, @RequestBody String status) {
        deliveryService.updateDeliveryStatus(trackingNumber, status);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/trackingNumber")
    public ResponseEntity<DeliveryDto> getDeliveryByTrackingNumber(@PathVariable String trackingNumber) {
        return ResponseEntity.ok(deliveryService.getDeliveryByTrackingNumber(trackingNumber));
    }

    @PostMapping
    public ResponseEntity<DeliveryDto> createDelivery(@RequestBody DeliveryDto deliveryDto) {
        return ResponseEntity.ok(deliveryService.createDelivery(deliveryDto));
    }

    @DeleteMapping("/trackingNumber")
    public ResponseEntity<Void> deleteDeliveryByTrackingNumber(@PathVariable String trackingNumber) {
        deliveryService.deleteDeliveryByTrackingNumber(trackingNumber);
        return ResponseEntity.ok().build();
    }

}
