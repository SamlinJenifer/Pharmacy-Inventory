package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Inventory;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.InventoryRepository;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> findAll() {
        return inventoryRepository.findAll();
    }

    public void save(Inventory inventory) {
        inventoryRepository.save(inventory);
    }

    public Optional<Inventory> findById(Integer id) {
        return inventoryRepository.findById(id);
    }

    public void deleteById(Integer id) {
        inventoryRepository.deleteById(id);
    }

    // New method: expired inventory
    public List<Inventory> getExpiredInventory() {
        LocalDate today = LocalDate.now();

        return inventoryRepository.findAll().stream()
                .filter(inv -> inv.getExpiryDate() != null &&
                        inv.getExpiryDate().toInstant()
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()
                                .isBefore(today))
                .toList();
    }
}
