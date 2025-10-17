package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestSupplierDto {
    private String username;
    private String password;
}
