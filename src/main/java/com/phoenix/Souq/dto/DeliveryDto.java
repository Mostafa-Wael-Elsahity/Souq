package com.phoenix.Souq.dto;

import com.phoenix.Souq.entity.DeliveryStatus;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class DeliveryDto {

    private LocalDateTime deliveryDate;
    private String trackingNumber;
    private DeliveryStatus status;
}
