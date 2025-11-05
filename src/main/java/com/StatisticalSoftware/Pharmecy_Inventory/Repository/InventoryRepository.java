package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

}
