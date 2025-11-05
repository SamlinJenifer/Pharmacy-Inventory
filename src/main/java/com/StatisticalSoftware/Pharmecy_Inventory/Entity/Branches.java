package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "branches")
public class Branches {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer branchId;
    private String name;
    private String address;
    private Long phone;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("branch")   // prevents infinite recursion
    private List<Inventory> inventory;
    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("branch")   // prevents infinite recursion
    private List<PurchaseOrders>  purchaseOrders;
    
    public Branches() {}

	public Branches( String name, String address, Long phone, List<Inventory> inventory,
			List<PurchaseOrders> purchaseOrders) {
		super();
		this.name = name;
		this.address = address;
		this.phone = phone;
		this.inventory = inventory;
		this.purchaseOrders = purchaseOrders;
	}
	
	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public List<Inventory> getInventory() {
		return inventory;
	}

	public void setInventory(List<Inventory> inventory) {
		this.inventory = inventory;
	}

	public List<PurchaseOrders> getPurchaseOrders() {
		return purchaseOrders;
	}

	public void setPurchaseOrders(List<PurchaseOrders> purchaseOrders) {
		this.purchaseOrders = purchaseOrders;
	}

	@Override
	public String toString() {
		return "Branches [branchId=" + branchId + ", name=" + name + ", address=" + address + ", phone=" + phone
				+ ", inventory=" + inventory + ", purchaseOrders=" + purchaseOrders + "]";
	}
	
}