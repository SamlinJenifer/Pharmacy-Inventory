package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Customers;

public interface CustomersRepository extends JpaRepository<Customers, Integer> {
}
