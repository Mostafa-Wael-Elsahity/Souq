package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.AdminDto;
import com.phoenix.Souq.entity.Admin;
import com.phoenix.Souq.mapper.AdminMapper;
import com.phoenix.Souq.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public List<Admin> getAllCustomers() {
        return AdminMapper.INSTANCE.toDtoList(adminService.getAllAdmins());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminDto> getAdminById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getAdminById(id));
    }

    @PostMapping
    public ResponseEntity<AdminDto> createAdmin(@Valid @RequestBody AdminDto adminDto) {
        System.out.println("adminDto = " + adminDto);
        return ResponseEntity.ok(adminService.createAdmin(adminDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDto> updateCustomer(@PathVariable Long id, @Valid @RequestBody AdminDto adminDto) {
        return ResponseEntity.ok(adminService.updateAdmin(id, adminDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        return ResponseEntity.noContent().build();
    }

}