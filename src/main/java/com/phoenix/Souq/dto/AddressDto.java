package com.phoenix.Souq.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class AddressDto {

    private String city;
    private String street;
    private String building;
    private String zipCode;
    private String country;
    private String region;
    private String additionalInfo;
}
