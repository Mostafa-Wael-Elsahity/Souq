package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.AdminDto;
import com.phoenix.Souq.entity.Admin;
import com.phoenix.Souq.mapper.AdminMapper;
import com.phoenix.Souq.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper = AdminMapper.INSTANCE;

    @Autowired
    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public AdminDto createAdmin(AdminDto adminDto) {
        Admin admin = AdminMapper.INSTANCE.toEntity(adminDto);
        return AdminMapper.INSTANCE.toDto(adminRepository.save(admin));
    }

    public AdminDto getAdminByEmail(String email) {
        Admin admin = adminRepository.findByEmail(email);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto getAdminByEmailAndPassword(String email, String password) {
        Admin admin = adminRepository.findByEmailAndPassword(email, password);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto updateAdmin(Long id, AdminDto adminDto) {
        Admin admin = adminRepository.findById(id).orElse(null);
        if (admin != null) {
            Admin updateAdmin = AdminMapper.INSTANCE.toEntity(adminDto);
            updateAdmin.setId(id);
            return AdminMapper.INSTANCE.toDto(adminRepository.save(updateAdmin));
        }
        return null;
    }

    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    public AdminDto getAdminById(Long id) {
        Admin admin = adminRepository.findById(id).orElse(null);
        if (admin != null) {
            return AdminMapper.INSTANCE.toDto(admin);
        }
        return null;
    }

    public AdminDto getAdminByEmailAndIdNot(String email, Long id) {
        Admin admin = adminRepository.findByEmailAndIdNot(email, id);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto getAdminByEmailAndPasswordAndIdNot(String email, String password, Long id) {
        Admin admin = adminRepository.findByEmailAndPasswordAndIdNot(email, password, id);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto getAdminByEmailAndIdNotAndEmail(String email, Long id, String email2) {
        Admin admin = adminRepository.findByEmailAndIdNotAndEmail(email, id, email2);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto getAdminByEmailAndPasswordAndIdNotAndEmail(String email, String password, Long id, String email2) {
        Admin admin = adminRepository.findByEmailAndPasswordAndIdNotAndEmail(email, password, id, email2);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public AdminDto getAdminByEmailAndPasswordAndIdNotAndEmailAndEmail(String email, String password, Long id, String email2, String email3) {
        Admin admin = adminRepository.findByEmailAndPasswordAndIdNotAndEmailAndEmail(email, password, id, email2, email3);
        return AdminMapper.INSTANCE.toDto(admin);
    }

    public List<AdminDto> getAllAdmins() {
        return AdminMapper.INSTANCE.toDtoList(adminRepository.findAll());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return adminRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Admin not found"));
    }

    public AdminDto convertToDto(Admin admin) {
        return adminMapper.toDto(admin);
    }

    public Admin convertToEntity(AdminDto adminDto) {
        return adminMapper.toEntity(adminDto);
    }
}
