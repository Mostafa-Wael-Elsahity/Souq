package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseSupplierDto {
    private SupplierDto supplier;
    private String token;
}
