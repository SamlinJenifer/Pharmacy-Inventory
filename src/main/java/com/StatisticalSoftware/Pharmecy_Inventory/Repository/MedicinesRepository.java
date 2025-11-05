package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Medicines;

public interface MedicinesRepository extends JpaRepository<Medicines, Integer> {

}
