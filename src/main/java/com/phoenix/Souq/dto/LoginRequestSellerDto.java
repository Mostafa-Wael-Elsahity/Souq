package com.phoenix.Souq.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestSellerDto {
    private String username;
    private String password;
}
