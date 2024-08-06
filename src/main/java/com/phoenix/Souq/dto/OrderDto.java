package com.phoenix.Souq.dto;

import com.phoenix.Souq.entity.OrderStatus;
import com.phoenix.Souq.entity.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class OrderDto {

    @NotNull
    private Integer quantity;

    @NotNull
    private LocalDateTime orderDate;

    @NotNull
    private Double totalPrice;

    @NotNull
    private OrderStatus status;

    @NotNull
    @CreationTimestamp
    private LocalDateTime createdAt;

    @NotNull
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @NotNull
    private PaymentMethod paymentMethod;
}
