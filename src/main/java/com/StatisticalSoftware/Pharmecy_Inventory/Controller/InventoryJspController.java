package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Inventory;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Medicines;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.BranchesService;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.InventoryService;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.MedicinesService;
@Controller
@RequestMapping("/inventory")
public class InventoryJspController {
	
	    @Autowired
	    private InventoryService inventoryService;

	    @Autowired
	    private BranchesService branchesService;

	    @Autowired
	    private MedicinesService medicinesService;

	    @GetMapping
	    public String listInventory(Model model) {
	        model.addAttribute("inventory", new Inventory());
	        model.addAttribute("inventoryList", inventoryService.findAll());
	        model.addAttribute("branches", branchesService.findAll());
	        model.addAttribute("medicines", medicinesService.findAll());
	     // Add expired inventory list
	        List<Inventory> expiredList = inventoryService.getExpiredInventory();
	        model.addAttribute("expiredList", expiredList);

	        return "inventory"; // inventory.jsp
	    }

	    @PostMapping("/save")
	    public String saveInventory(@ModelAttribute("inventory") Inventory inventory) {
	        inventoryService.save(inventory);
	        return "redirect:/inventory";
	    }

//	    @GetMapping("/edit/{id}")
//	    public String editInventory(@PathVariable int id, Model model) {
//	        Inventory inv = inventoryService.findById(id).orElse(new Inventory());
//	        model.addAttribute("inventory", inv);
//	        model.addAttribute("inventoryList", inventoryService.findAll());
//	        model.addAttribute("branches", branchesService.findAll());
//	        model.addAttribute("medicines", medicinesService.findAll());
//	        return "inventory";
//	    }
	    @GetMapping("/edit/{id}")
	    public String editInventory(@PathVariable int id, Model model) {
	        Inventory inv = inventoryService.findById(id).orElse(new Inventory());
	        model.addAttribute("inventory", inv);
	        model.addAttribute("branches", branchesService.findAll());
	        model.addAttribute("medicines", medicinesService.findAll());
	        return "inventory_edit"; // ✅ go to inventory_edit.jsp
	    }
	    @PostMapping("/update")
	    public String updateInventory(@ModelAttribute("inventory") Inventory inventory) {
	        inventoryService.save(inventory); // save() handles both create/update
	        return "redirect:/inventory";
	    }


	    @GetMapping("/delete/{id}")
	    public String deleteInventory(@PathVariable int id) {
	        inventoryService.deleteById(id);
	        return "redirect:/inventory";
	    }
	}
