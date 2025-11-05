package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.PurchaseOrders;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.PurchaseOrdersRepository;

@Service
public class PurchaseOrdersService {

    @Autowired
    private PurchaseOrdersRepository purchaseOrdersRepository;

    // Save a single purchase order
    public PurchaseOrders save(PurchaseOrders purchaseOrder) {
        return purchaseOrdersRepository.save(purchaseOrder);
    }

    // Save multiple purchase orders
    public List<PurchaseOrders> saveAll(List<PurchaseOrders> purchaseOrders) {
        return purchaseOrdersRepository.saveAll(purchaseOrders);
    }

    // Get all purchase orders
    public List<PurchaseOrders> findAll() {
        return purchaseOrdersRepository.findAll();
    }

    // Find purchase order by ID
    public Optional<PurchaseOrders> findById(int id) {
        return purchaseOrdersRepository.findById(id);
    }

    // Update purchase order
    public PurchaseOrders updateById(int id, PurchaseOrders updatedOrder) {
        return purchaseOrdersRepository.findById(id).map(order -> {
            order.setBranch(updatedOrder.getBranch());
            order.setSupplier(updatedOrder.getSupplier());
            order.setOrder_date(updatedOrder.getOrder_date());
            order.setExpected_delivery(updatedOrder.getExpected_delivery());
            order.setStatus(updatedOrder.getStatus());
            return purchaseOrdersRepository.save(order);
        }).orElseThrow(() -> new RuntimeException("Purchase Order not found with id " + id));
    }
   
    // Delete by ID
    public void deleteById(int id) {
        purchaseOrdersRepository.deleteById(id);
    }

    // Delete all
    public void deleteAll() {
        purchaseOrdersRepository.deleteAll();
    }
}