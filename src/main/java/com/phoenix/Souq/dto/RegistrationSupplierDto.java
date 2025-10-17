package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationSupplierDto {
    private String name;
    private String username;
    private String email;
    private String password;
    private String phoneNumber;
}
