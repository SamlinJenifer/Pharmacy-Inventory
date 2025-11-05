package com.StatisticalSoftware.Pharmecy_Inventory.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Customers;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.CustomersService;

@RestController
@RequestMapping("/customers")
public class CustomersController {

    @Autowired
    private CustomersService customersService;

    @PostMapping("/saveAll")
    public List<Customers> saveAll(@RequestBody List<Customers> customers) {
        return customersService.saveAll(customers);
    }

    @GetMapping("/findAll")
    public List<Customers> findAll() {
        return customersService.findAll();
    }

    @GetMapping("/findById/{id}")
    public Optional<Customers> findById(@PathVariable int id) {
        return customersService.findById(id);
    }

    @PutMapping("/updateById/{id}")
    public Customers updateById(@PathVariable int id, @RequestBody Customers customer) {
        return customersService.updateById(id, customer);
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable int id) {
        customersService.deleteById(id);
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll() {
        customersService.deleteAll();
    }
}