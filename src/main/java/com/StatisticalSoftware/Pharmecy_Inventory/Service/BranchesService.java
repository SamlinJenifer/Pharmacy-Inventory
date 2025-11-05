package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Branches;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.BranchesRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BranchesService {

    @Autowired
    private BranchesRepository branchesRepository;

    // Get all branches
    public List<Branches> findAll() {
        return branchesRepository.findAll();
    }

    // Find branch by ID
    public Optional<Branches> findById(int id) {
        return branchesRepository.findById(id);
    }

    // Save branch (new)
    public Branches save(Branches branch) {
        return branchesRepository.save(branch);
    }

    // Update branch
    public Branches updateById(int id, Branches updatedBranch) {
        return branchesRepository.findById(id).map(branch -> {
            branch.setName(updatedBranch.getName());
            branch.setAddress(updatedBranch.getAddress());
            branch.setPhone(updatedBranch.getPhone());
            return branchesRepository.save(branch);
        }).orElseThrow(() -> new RuntimeException("Branch not found with id " + id));
    }

    // Delete branch
    public void deleteById(int id) {
        branchesRepository.deleteById(id);
    }
   

        
        public Branches getBranchById(int id) {
            return branchesRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Branch not found with id " + id));
        }

        
        public Branches updateBranch(int id, Branches updatedBranch) {
            return branchesRepository.findById(id).map(branch -> {
                branch.setName(updatedBranch.getName());
                branch.setAddress(updatedBranch.getAddress());
                branch.setPhone(updatedBranch.getPhone());
                return branchesRepository.save(branch);
            }).orElseThrow(() -> new RuntimeException("Branch not found with id " + id));
        }
       
     
    }
    

