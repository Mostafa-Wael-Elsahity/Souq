package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class DiscountDto {
    private Integer Percentage;
    private String discountType;
    private String discountCode;
    private Integer amount;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
