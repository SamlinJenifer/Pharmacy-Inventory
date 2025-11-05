//package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
//
//import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Inventory;
//import com.StatisticalSoftware.Pharmecy_Inventory.Repository.InventoryRepository;
//import com.StatisticalSoftware.Pharmecy_Inventory.Service.InventoryService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//@RestController
//@RequestMapping("/api/inventory")
//public class InventoryController {
//
//    @Autowired
//    private InventoryService inventoryService;
//
//    @GetMapping
//    public List<Inventory> getAllInventory() {
//        return inventoryService.getAllInventory();
//    }
//
//    @GetMapping("/{id}")
//    public Inventory getInventoryById(@PathVariable int id) {
//        return inventoryService.getInventoryById(id);
//    }
//
//    @PostMapping
//    public Inventory createInventory(@RequestBody Inventory inventory) {
//        return inventoryService.saveInventory(inventory);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteInventory(@PathVariable int id) {
//        inventoryService.deleteInventory(id);
//    }
//}
