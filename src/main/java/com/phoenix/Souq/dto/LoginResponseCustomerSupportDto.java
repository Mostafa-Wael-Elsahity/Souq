package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseCustomerSupportDto {
    private CustomerSupportDto customerSupport;
    private String token;
}
