package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.*;
import com.phoenix.Souq.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/admin/login")
    public ResponseEntity<LoginResponseAdminDto> loginAdmin(@RequestBody LoginRequestAdminDto loginResponseAdminDto) {
        return ResponseEntity.ok(authenticationService.loginAdmin(loginResponseAdminDto));
    }

    @PostMapping("/admin/register")
    public ResponseEntity<RegistrationAdminDto> registerAdmin(@RequestBody RegistrationAdminDto registrationAdminDto) {
        return ResponseEntity.ok(authenticationService.registerAdmin(registrationAdminDto));
    }

    @PostMapping("/customer/login")
    public ResponseEntity<LoginResponseCustomerDto> loginCustomer(@RequestBody LoginRequestCustomerDto loginRequestCustomerDto) {
        return ResponseEntity.ok(authenticationService.loginCustomer(loginRequestCustomerDto));
    }

    @PostMapping("/customer/register")
    public ResponseEntity<RegistrationCustomerDto> registerCustomer(@RequestBody RegistrationCustomerDto registrationCustomerDto) {
        return ResponseEntity.ok(authenticationService.registerCustomer(registrationCustomerDto));
    }

    @PostMapping("/seller/login")
    public ResponseEntity<LoginResponseSellerDto> loginSeller(@RequestBody LoginRequestSellerDto loginRequestSellerDto) {
        return ResponseEntity.ok(authenticationService.loginSeller(loginRequestSellerDto));
    }

    @PostMapping("/seller/register")
    public ResponseEntity<RegistrationSellerDto> registerSeller(@RequestBody RegistrationSellerDto registrationSellerDto) {
        return ResponseEntity.ok(authenticationService.registerSeller(registrationSellerDto));
    }

    @PostMapping("/customerSupport/login")
    public ResponseEntity<LoginResponseCustomerSupportDto> loginCustomerSupport(@RequestBody LoginRequestCustomerSupportDto loginRequestCustomerSupportDto) {
        return ResponseEntity.ok(authenticationService.loginCustomerSupport(loginRequestCustomerSupportDto));
    }

    @PostMapping("/customerSupport/register")
    public ResponseEntity<RegistrationCustomerSupportDto> registerCustomerSupport(@RequestBody RegistrationCustomerSupportDto registrationCustomerSupportDto) {
        return ResponseEntity.ok(authenticationService.registerCustomerSupport(registrationCustomerSupportDto));
    }

    @PostMapping("/supplier/login")
    public ResponseEntity<LoginResponseSupplierDto> loginSupplier(@RequestBody LoginRequestSupplierDto loginRequestSupplierDto) {
        return ResponseEntity.ok(authenticationService.loginSupplier(loginRequestSupplierDto));
    }

    @PostMapping("/supplier/register")
    public ResponseEntity<RegistrationSupplierDto> registerSupplier(@RequestBody RegistrationSupplierDto registrationSupplierDto) {
        return ResponseEntity.ok(authenticationService.registerSupplier(registrationSupplierDto));
    }

    @PostMapping("/admin/logout")
    public ResponseEntity<Void> logoutAdmin(@RequestHeader("Authorization") String token) {
        authenticationService.logoutAdmin(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/customer/logout")
    public ResponseEntity<Void> logoutCustomer(@RequestHeader("Authorization") String token) {
        authenticationService.logoutCustomer(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/seller/logout")
    public ResponseEntity<Void> logoutSeller(@RequestHeader("Authorization") String token) {
        authenticationService.logoutSeller(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/customerSupport/logout")
    public ResponseEntity<Void> logoutCustomerSupport(@RequestHeader("Authorization") String token) {
        authenticationService.logoutCustomerSupport(token);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/supplier/logout")
    public ResponseEntity<Void> logoutSupplier(@RequestHeader("Authorization") String token) {
        authenticationService.logoutSupplier(token);
        return ResponseEntity.ok().build();
    }
}
