package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Customers;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.CustomersRepository;

@Service
public class CustomersService {

    @Autowired
    private CustomersRepository customersRepository;

    public List<Customers> saveAll(List<Customers> customers) {
        return customersRepository.saveAll(customers);
    }

    public List<Customers> findAll() {
        return customersRepository.findAll();
    }

    public Optional<Customers> findById(int id) {
        return customersRepository.findById(id);
    }

    public Customers updateById(int id, Customers updatedCustomer) {
        return customersRepository.findById(id).map(customer -> {
            customer.setName(updatedCustomer.getName());
            customer.setPhone(updatedCustomer.getPhone());
            customer.setEmail(updatedCustomer.getEmail());
            customer.setAddress(updatedCustomer.getAddress());
            return customersRepository.save(customer);
        }).orElseThrow(() -> new RuntimeException("Customer not found with id " + id));
    }

    public void deleteById(int id) {
        customersRepository.deleteById(id);
    }

    public void deleteAll() {
        customersRepository.deleteAll();
    }
}