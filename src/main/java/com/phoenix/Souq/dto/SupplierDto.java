package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class SupplierDto {
    private String name;
    private String email;
    private String phone;
}
