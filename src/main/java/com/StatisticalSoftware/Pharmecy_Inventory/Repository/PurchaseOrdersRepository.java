package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.PurchaseOrders;

@Repository
public interface PurchaseOrdersRepository extends JpaRepository<PurchaseOrders, Integer> {
}
