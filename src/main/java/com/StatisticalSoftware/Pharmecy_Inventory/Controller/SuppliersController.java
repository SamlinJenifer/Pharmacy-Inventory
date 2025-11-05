//package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Suppliers;
//import com.StatisticalSoftware.Pharmecy_Inventory.Service.SuppliersService;
//
//@RestController
//@RequestMapping("/suppliers")
//public class SuppliersController {
//
//    @Autowired
//    private SuppliersService suppliersService;
//
//    @PostMapping("/saveAll")
//    public List<Suppliers> saveAll(@RequestBody List<Suppliers> suppliers) {
//        return suppliersService.saveAll(suppliers);
//    }
//
//    @GetMapping("/findAll")
//    public List<Suppliers> findAll() {
//        return suppliersService.findAll();
//    }
//
//    @GetMapping("/findById/{id}")
//    public Optional<Suppliers> findById(@PathVariable int id) {
//        return suppliersService.findById(id);
//    }
//
//    @PutMapping("/updateById/{id}")
//    public Suppliers updateById(@PathVariable int id, @RequestBody Suppliers supplier) {
//        return suppliersService.updateById(id, supplier);
//    }
//
//    @DeleteMapping("/deleteById/{id}")
//    public void deleteById(@PathVariable int id) {
//        suppliersService.deleteById(id);
//    }
//
//    @DeleteMapping("/deleteAll")
//    public void deleteAll() {
//        suppliersService.deleteAll();
//    }
//}
