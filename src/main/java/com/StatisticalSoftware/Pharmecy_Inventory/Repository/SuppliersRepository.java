package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Suppliers;

public interface SuppliersRepository extends JpaRepository<Suppliers, Integer> {
	
}
