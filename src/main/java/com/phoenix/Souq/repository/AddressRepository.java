package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findAll();

    Address findByZipCodeAndCountry(String zipCode, String country);

    Address findByZipCodeAndCountryAndRegion(String zipCode, String country, String region);

    Address findByZipCodeAndCountryAndRegionAndCity(String zipCode, String country, String region, String city);

    Address findByZipCodeAndCountryAndRegionAndCityAndStreet(String zipCode, String country, String region, String city, String street);

    Address findByZipCodeAndCountryAndRegionAndCityAndStreetAndBuilding(String zipCode, String country, String region, String city, String street, String building);

    Address findByZipCodeAndCountryAndRegionAndCityAndStreetAndBuildingAndAdditionalInfo(String zipCode, String country, String region, String city, String street, String building, String additionalInfo);

    Address findByCountry(String country);

    Address findByCountryAndRegion(String country, String region);

    Address findByCountryAndRegionAndCity(String country, String region, String city);

    Address findByCountryAndRegionAndCityAndStreet(String country, String region, String city, String street);

    Address findByCountryAndRegionAndCityAndStreetAndBuilding(String country, String region, String city, String street, String building);

}
