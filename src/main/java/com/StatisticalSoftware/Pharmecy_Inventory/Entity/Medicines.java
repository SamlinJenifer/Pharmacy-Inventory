package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
public class Medicines {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer medicine_id;
    private String name;
    private String generic_name;
    private String dosage_form;
    private String strength;
    private String manufacturer;

    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("medicine")   // prevents infinite recursion
    private List<Inventory> inventory;

    public Medicines() {}
    public Medicines( String name, String generic_name, String dosage_form,
                     String strength, String manufacturer, List<Inventory> inventory) {
        this.name = name;
        this.generic_name = generic_name;
        this.dosage_form = dosage_form;
        this.strength = strength;
        this.manufacturer = manufacturer;
        this.inventory = inventory;
    }
	public Integer getMedicine_id() {
		return medicine_id;
	}
	public void setMedicine_id(Integer medicine_id) {
		this.medicine_id = medicine_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGeneric_name() {
		return generic_name;
	}
	public void setGeneric_name(String generic_name) {
		this.generic_name = generic_name;
	}
	public String getDosage_form() {
		return dosage_form;
	}
	public void setDosage_form(String dosage_form) {
		this.dosage_form = dosage_form;
	}
	public String getStrength() {
		return strength;
	}
	public void setStrength(String strength) {
		this.strength = strength;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public List<Inventory> getInventory() {
		return inventory;
	}
	public void setInventory(List<Inventory> inventory) {
		this.inventory = inventory;
	}

}