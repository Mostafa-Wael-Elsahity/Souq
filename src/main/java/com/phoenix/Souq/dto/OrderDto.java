package com.phoenix.Souq.dto;

import com.phoenix.Souq.entity.OrderStatus;
import com.phoenix.Souq.entity.PaymentMethod;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class OrderDto {
    private Long id;
    private Integer quantity;
    private LocalDateTime orderDate;
    private Double totalPrice;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PaymentMethod paymentMethod;
}