package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Suppliers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer supplier_id;
    private String name;
    private String contact_person;
    private Long phone;
    private String email;
    private String address;
    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("supplier")  
    private List<PurchaseOrders>  purchaseOrders;
    public Suppliers() {}
	public Suppliers( String name, String contact_person, Long phone, String email, String address,
			List<PurchaseOrders> purchaseOrders) {
		this.name = name;
		this.contact_person = contact_person;
		this.phone = phone;
		this.email = email;
		this.address = address;
		this.purchaseOrders = purchaseOrders;
	}
	public Integer getSupplier_id() {
		return supplier_id;
	}
	public void setSupplier_id(Integer supplier_id) {
		this.supplier_id = supplier_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getContact_person() {
		return contact_person;
	}
	public void setContact_person(String contact_person) {
		this.contact_person = contact_person;
	}
	public Long getPhone() {
		return phone;
	}
	public void setPhone(Long phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<PurchaseOrders> getPurchaseOrders() {
		return purchaseOrders;
	}
	public void setPurchaseOrders(List<PurchaseOrders> purchaseOrders) {
		this.purchaseOrders = purchaseOrders;
	}
	@Override
	public String toString() {
		return "Suppliers [supplier_id=" + supplier_id + ", name=" + name + ", contact_person=" + contact_person
				+ ", phone=" + phone + ", email=" + email + ", address=" + address + ", purchaseOrders="
				+ purchaseOrders + "]";
	}
}