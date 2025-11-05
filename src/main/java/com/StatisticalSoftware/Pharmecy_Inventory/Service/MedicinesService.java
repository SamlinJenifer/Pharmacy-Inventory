package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Medicines;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.MedicinesRepository;
import java.util.List;
import java.util.Optional;

@Service
public class MedicinesService {

    @Autowired
    private MedicinesRepository medicinesRepository;

    public void save(Medicines medicine) {
        medicinesRepository.save(medicine);
    }
    public List<Medicines> findAll() {
        return medicinesRepository.findAll();
    }

    public Optional<Medicines> findById(Integer id) {
        return medicinesRepository.findById(id);
    }
    
    public Medicines getMedicineById(Integer id) {
        return medicinesRepository.findById(id).orElse(null);
    }

    public void saveOrUpdate(Medicines medicine) {
    	medicinesRepository.save(medicine); // save() works for both insert & update
    }

//    public Medicines updateById(int id, Medicines updatedMedicine) {
//        return medicinesRepository.findById(id).map(med -> {
//            med.setName(updatedMedicine.getName());
//            med.setGeneric_name(updatedMedicine.getGeneric_name());
//            med.setDosage_form(updatedMedicine.getDosage_form());
//            med.setStrength(updatedMedicine.getStrength());
//            med.setManufacturer(updatedMedicine.getManufacturer());
//            return medicinesRepository.save(med);
//        }).orElseThrow(() -> new RuntimeException("Medicine not found with id " + id));
//    }
//    
    public Medicines updateMedicines(int id, Medicines updatedMedicine) {
        return medicinesRepository.findById(id).map(med -> {
            med.setName(updatedMedicine.getName());
            med.setGeneric_name(updatedMedicine.getGeneric_name());
            med.setDosage_form(updatedMedicine.getDosage_form());
            med.setStrength(updatedMedicine.getStrength());
            med.setManufacturer(updatedMedicine.getManufacturer());
            return medicinesRepository.save(med);
        }).orElseThrow(() -> new RuntimeException("Medicine not found with id " + id));
    }

    public void deleteById(int id) {
        medicinesRepository.deleteById(id);
    }

    public void deleteAll() {
        medicinesRepository.deleteAll();
    }
}