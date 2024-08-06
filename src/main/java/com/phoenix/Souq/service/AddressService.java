package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.AddressDto;
import com.phoenix.Souq.mapper.AddressMapper;
import com.phoenix.Souq.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    private final AddressRepository addressRepository;

    @Autowired
    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public AddressRepository getAddressRepository() {
        return addressRepository;
    }

    public List<AddressDto> getAllAddresses() {
        return addressRepository.findAll().stream().map(AddressMapper.INSTANCE::toDto).toList();
    }

    public AddressDto getAddressByZipCodeAndCountry(String zipCode, String country) {
        return AddressMapper.INSTANCE.toDto(addressRepository.findByZipCodeAndCountry(zipCode, country));
    }

    public AddressDto getAddressByZipCodeAndCountryAndRegion(String zipCode, String country, String region) {
        return AddressMapper.INSTANCE.toDto(addressRepository.findByZipCodeAndCountryAndRegion(zipCode, country, region));
    }

    public AddressDto getAddressByZipCodeAndCountryAndRegionAndCity(String zipCode, String country, String region, String city) {
        return AddressMapper.INSTANCE.toDto(addressRepository.findByZipCodeAndCountryAndRegionAndCity(zipCode, country, region, city));
    }

    public AddressDto getAddressByZipCodeAndCountryAndRegionAndCityAndStreet(String zipCode, String country, String region, String city, String street) {
        return AddressMapper.INSTANCE.toDto(addressRepository.findByZipCodeAndCountryAndRegionAndCityAndStreet(zipCode, country, region, city, street));
    }

    public AddressDto getAddressByZipCodeAndCountryAndRegionAndCityAndStreetAndBuilding(String zipCode, String country, String region, String city, String street, String building) {
        return AddressMapper.INSTANCE.toDto(addressRepository.findByZipCodeAndCountryAndRegionAndCityAndStreetAndBuilding(zipCode, country, region, city, street, building));
    }


}
