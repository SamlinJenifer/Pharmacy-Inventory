package com.StatisticalSoftware.Pharmecy_Inventory.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Suppliers;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.SuppliersService;

@Controller
	@RequestMapping("/suppliers")
	public class SuppliersJspController {


	    @Autowired
	    private SuppliersService suppliersService;

	    @GetMapping
	    public String listSuppliers(Model model) {
	        model.addAttribute("supplier", new Suppliers());
	        model.addAttribute("suppliers", suppliersService.findAll());
	        return "suppliers"; // suppliers.jsp
	    }

	    @PostMapping("/save")
	    public String saveSupplier(@ModelAttribute("supplier") Suppliers supplier) {
	        suppliersService.saveAll(supplier);
	        return "redirect:/suppliers";
	    }
	    @PostMapping("/update")
	    public String updateSupplier(@ModelAttribute("supplier") Suppliers supplier) {
	        suppliersService.saveAll(supplier);
	        return "redirect:/suppliers";
	    }
//	    @GetMapping("/edit/{id}")
//	    public String editSupplier(@PathVariable int id, Model model) {
//	        Suppliers supplier = suppliersService.findById(id).orElse(new Suppliers());
//	        model.addAttribute("supplier", supplier);
//	        model.addAttribute("suppliers", suppliersService.findAll());
//	        return "edit-supplier"; // edit-supplier.jsp
//	    }
	    @GetMapping("/edit/{id}")
	    public String editSupplier(@PathVariable("id") int id, Model model) {
	        Suppliers supplier = suppliersService.findById(id);
	        model.addAttribute("supplier", supplier);
	        return "edit-supplier"; // edit-supplier.jsp
	    }


	    @GetMapping("/delete/{id}")
	    public String deleteSupplier(@PathVariable int id) {
	        suppliersService.deleteById(id);
	        return "redirect:/suppliers";
	    }
	}
