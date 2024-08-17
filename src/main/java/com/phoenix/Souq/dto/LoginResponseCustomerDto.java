package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseCustomerDto {
    private CustomerDto customer;
    private String token;
}
