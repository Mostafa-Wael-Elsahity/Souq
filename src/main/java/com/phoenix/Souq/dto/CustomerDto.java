package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Setter
@Getter
public class CustomerDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String username;

    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;

    @Email
    private String email;

    @Size(min = 10, max = 12, message = "Phone number must be 10 digits long")
    private String phoneNumber;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isActive;
    private boolean isVerified;
}