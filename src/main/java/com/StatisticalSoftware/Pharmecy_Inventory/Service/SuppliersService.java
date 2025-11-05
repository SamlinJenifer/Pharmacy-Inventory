package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Suppliers;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.SuppliersRepository;

@Service
public class SuppliersService {

    @Autowired
    private SuppliersRepository suppliersRepository;

    public Suppliers saveAll(Suppliers suppliers) {
        return suppliersRepository.save(suppliers);
    }

    public List<Suppliers> findAll() {
        return suppliersRepository.findAll();
    }

    public Suppliers findById(int id) {
        return suppliersRepository.findById(id).orElse(null);
    }

    public Suppliers updateById(int id, Suppliers updatedSupplier) {
        return suppliersRepository.findById(id).map(sup -> {
            sup.setName(updatedSupplier.getName());
            sup.setContact_person(updatedSupplier.getContact_person());
            sup.setPhone(updatedSupplier.getPhone());
            sup.setEmail(updatedSupplier.getEmail());
            sup.setAddress(updatedSupplier.getAddress());
            return suppliersRepository.save(sup);
        }).orElseThrow(() -> new RuntimeException("Supplier not found with id " + id));
    }

    public void deleteById(int id) {
        suppliersRepository.deleteById(id);
    }

    public void deleteAll() {
        suppliersRepository.deleteAll();
    }
}