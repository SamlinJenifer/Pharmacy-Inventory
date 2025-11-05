package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "purchase_orders")
public class PurchaseOrders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer po_id;

    @ManyToOne
    @JoinColumn(name = "branchId", nullable = false)
    private Branches branch;

    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = false)
    private Suppliers supplier;

    private LocalDate order_date;
    private String expected_delivery;
    private String status;

    // Default constructor
    public PurchaseOrders() {}

    // Constructor with fields
    public PurchaseOrders( Branches branch, Suppliers supplier, 
                          LocalDate order_date, String expected_delivery, String status) {
        this.branch = branch;
        this.supplier = supplier;
        this.order_date = order_date;
        this.expected_delivery = expected_delivery;
        this.status = status;
    }

    // Getters and Setters
    public Integer getPo_id() {
        return po_id;
    }

    public void setPo_id(Integer po_id) {
        this.po_id = po_id;
    }

    public Branches getBranch() {
        return branch;
    }

    public void setBranch(Branches branch) {
        this.branch = branch;
    }

    public Suppliers getSupplier() {
        return supplier;
    }

    public void setSupplier(Suppliers supplier) {
        this.supplier = supplier;
    }

    public LocalDate getOrder_date() {
        return order_date;
    }

    public void setOrder_date(LocalDate order_date) {
        this.order_date = order_date;
    }

    public String getExpected_delivery() {
        return expected_delivery;
    }

    public void setExpected_delivery(String expected_delivery) {
        this.expected_delivery = expected_delivery;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}