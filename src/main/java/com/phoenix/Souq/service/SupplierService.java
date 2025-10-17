package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.SupplierDto;
import com.phoenix.Souq.entity.Supplier;
import com.phoenix.Souq.mapper.SupplierMapper;
import com.phoenix.Souq.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SupplierService implements UserDetailsService {
    private final SupplierRepository supplierRepository;

    @Autowired
    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public SupplierDto createSupplier(SupplierDto supplierDto) {
        Supplier supplier = SupplierMapper.INSTANCE.toEntity(supplierDto);
        return SupplierMapper.INSTANCE.toDto(supplierRepository.save(supplier));
    }

    public SupplierDto getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow(() -> new IllegalStateException("Supplier with id " + id + " does not exist"));
        return SupplierMapper.INSTANCE.toDto(supplier);
    }

    public SupplierDto updateSupplier(Long id, SupplierDto supplierDto) {
        Supplier supplier = SupplierMapper.INSTANCE.toEntity(supplierDto);
        supplier.setId(id);
        return SupplierMapper.INSTANCE.toDto(supplierRepository.save(supplier));
    }

    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return supplierRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Supplier with username " + username + " not found"));
    }
}
