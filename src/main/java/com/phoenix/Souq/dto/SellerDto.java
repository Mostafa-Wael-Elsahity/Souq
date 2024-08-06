package com.phoenix.Souq.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class SellerDto {

    private String firstName;
    private String lastName;

    @NotNull
    @Size(min = 5, message = "Username must be at least 5 characters long")
    private String username;

    @NotNull
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;

    @NotNull
    @Email
    private String email;

    @Size(min = 10, max = 12, message = "Phone number must be 10 digits long and must be a valid phone number")
    private String phoneNumber;
    private String imageUrl;
    private boolean isActive;
    private boolean isVerified;
}
