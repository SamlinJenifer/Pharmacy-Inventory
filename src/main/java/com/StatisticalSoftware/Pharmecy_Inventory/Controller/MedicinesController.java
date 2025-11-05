//package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Medicines;
//import com.StatisticalSoftware.Pharmecy_Inventory.Service.MedicinesService;
//
//@RestController
//@RequestMapping("/medicines")
//public class MedicinesController {
//
//    @Autowired
//    private MedicinesService medicinesService;
//
//    @PostMapping("/saveAll")
//    public Medicines saveAll(@RequestBody Medicines medicines) {
//        return medicinesService.save(medicines);
//    }
//
//    @GetMapping("/findAll")
//    public List<Medicines> findAll() {
//        return medicinesService.findAll();
//    }
//
//    @GetMapping("/findById/{id}")
//    public Optional<Medicines> findById(@PathVariable int id) {
//        return medicinesService.findById(id);
//    }
//
//    @PutMapping("/updateById/{id}")
//    public Medicines updateById(@PathVariable int id, @RequestBody Medicines medicine) {
//        return medicinesService.updateById(id, medicine);
//    }
//
//    @DeleteMapping("/deleteById/{id}")
//    public void deleteById(@PathVariable int id) {
//        medicinesService.deleteById(id);
//    }
//
//    @DeleteMapping("/deleteAll")
//    public void deleteAll() {
//        medicinesService.deleteAll();
//    }
//}
