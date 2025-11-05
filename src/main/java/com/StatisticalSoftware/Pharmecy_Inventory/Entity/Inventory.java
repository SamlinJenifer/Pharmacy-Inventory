package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer inventory_id;

    @ManyToOne
    @JoinColumn(name = "branchId", nullable = false)
    @JsonIgnoreProperties("inventory")   // ignore inventories inside branch
    private Branches branch;

    @ManyToOne
    @JoinColumn(name = "medicine_id")
    @JsonIgnoreProperties("inventory")   // ignore inventories inside medicine
    private Medicines medicine;

    private int batchnumber;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expiryDate;
    private Integer quantity;
    private Integer record_Level;

    public Inventory() {}
    public Inventory( Branches branch, Medicines medicine, Integer batchnumber,
                     Date expiryDate, Integer quantity, Integer record_Level) {
        this.branch = branch;
        this.medicine = medicine;
        this.batchnumber = batchnumber;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.record_Level = record_Level;
    }
	public Integer getInventory_id() {
		return inventory_id;
	}
	public void setInventory_id(Integer inventory_id) {
		this.inventory_id = inventory_id;
	}
	public Branches getBranch() {
		return branch;
	}
	public void setBranch(Branches branch) {
		this.branch = branch;
	}
	public Medicines getMedicine() {
		return medicine;
	}
	public void setMedicine(Medicines medicine) {
		this.medicine = medicine;
	}
	public Integer getBatchnumber() {
		return batchnumber;
	}
	public void setBatchnumber(Integer batchnumber) {
		this.batchnumber = batchnumber;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Integer getRecord_Level() {
		return record_Level;
	}
	public void setRecord_Level(Integer record_Level) {
		this.record_Level = record_Level;
	}

}