package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.InventoryDto;
import com.phoenix.Souq.entity.Inventory;
import com.phoenix.Souq.mapper.InventoryMapper;
import com.phoenix.Souq.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    @Autowired
    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<InventoryDto> getInventoryByQuantity(Integer quantity) {
        return InventoryMapper.INSTANCE.toDtoList(inventoryRepository.findByQuantity(quantity));
    }

    public List<InventoryDto> getInventoryByPrice(Double price) {
        return InventoryMapper.INSTANCE.toDtoList(inventoryRepository.findByPrice(price));
    }

    public InventoryDto createInventory(InventoryDto inventoryDto) {
        return InventoryMapper.INSTANCE.toDto(inventoryRepository.save(InventoryMapper.INSTANCE.toEntity(inventoryDto)));
    }

    public InventoryDto updateInventory(Long id, InventoryDto inventoryDto) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Inventory with id " + id + " does not exist"));
        Inventory updatedInventory = InventoryMapper.INSTANCE.toEntity(inventoryDto);
        updatedInventory.setId(inventory.getId());
        return InventoryMapper.INSTANCE.toDto(inventoryRepository.save(updatedInventory));
    }


}
