package com.StatisticalSoftware.Pharmecy_Inventory.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Branches;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.PurchaseOrders;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Suppliers;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.BranchesService;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.PurchaseOrdersService;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.SuppliersService;

import java.util.List;

@Controller
@RequestMapping("/purchaseOrders")
public class PurchaseOrdersController {

	    @Autowired
	    private PurchaseOrdersService purchaseOrdersService;

	    @Autowired
	    private BranchesService branchesService;

	    @Autowired
	    private SuppliersService suppliersService;

	    @GetMapping
	    public String listPurchaseOrders(Model model) {
	        model.addAttribute("purchaseOrder", new PurchaseOrders());
	        model.addAttribute("purchaseOrders", purchaseOrdersService.findAll());
	        model.addAttribute("branches", branchesService.findAll());
	        model.addAttribute("suppliers", suppliersService.findAll());
	        return "purchaseOrders"; // purchaseOrders.jsp
	    }

	    @PostMapping("/save")
	    public String savePurchaseOrder(@ModelAttribute("purchaseOrder") PurchaseOrders purchaseOrder) {
	        purchaseOrdersService.save(purchaseOrder);
	        return "redirect:/purchaseOrders";
	    }

//	    @GetMapping("/edit/{id}")
//	    public String editPurchaseOrder(@PathVariable int id, Model model) {
//	        PurchaseOrders po = purchaseOrdersService.findById(id).orElse(new PurchaseOrders());
//	        model.addAttribute("purchaseOrder", po);
//	        model.addAttribute("purchaseOrders", purchaseOrdersService.findAll());
//	        model.addAttribute("branches", branchesService.findAll());
//	        model.addAttribute("suppliers", suppliersService.findAll());
//	        return "purchaseOrders";
//	    }
	    @GetMapping("/edit/{id}")
	    public String showEditForm(@PathVariable int id, Model model) {
	        PurchaseOrders existingPO = purchaseOrdersService.findById(id)
	                .orElseThrow(() -> new IllegalArgumentException("Invalid PO ID: " + id));
	        model.addAttribute("purchaseOrder", existingPO);
	        model.addAttribute("branches", branchesService.findAll());
	        model.addAttribute("suppliers", suppliersService.findAll());
	        return "edit-purchaseOrder"; // edit-purchaseOrder.jsp
	    }

	    // Update purchase order
	    @PostMapping("/update")
	    public String updatePurchaseOrder(@ModelAttribute("purchaseOrder") PurchaseOrders purchaseOrder) {
	        purchaseOrdersService.save(purchaseOrder); // same method can handle update
	        return "redirect:/purchaseOrders";
	    }
	    @GetMapping("/delete/{id}")
	    public String deletePurchaseOrder(@PathVariable int id) {
	        purchaseOrdersService.deleteById(id);
	        return "redirect:/purchaseOrders";
	    }
	}
