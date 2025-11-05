package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Medicines;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.MedicinesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/medicines")
public class MedicinesJspController {


	    @Autowired
	    private MedicinesService medicinesService;

	    @GetMapping
	    public String listMedicines(Model model) {
	        model.addAttribute("medicine", new Medicines());
	        model.addAttribute("medicines", medicinesService.findAll());
	        return "medicines"; // medicines.jsp
	    }

	    @PostMapping("/save")
	    public String saveMedicine(@ModelAttribute("medicine") Medicines medicine) {
	        medicinesService.save(medicine);
	        return "redirect:/medicines";
	    }

//	    @GetMapping("/edit/{id}")
//	    public String editMedicine(@PathVariable int id, Model model) {
//	        Medicines med = medicinesService.findById(id).orElse(new Medicines());
//	        model.addAttribute("medicine", med);
//	        model.addAttribute("medicines", medicinesService.findAll());
//	        return "medicines";
//	    }
	    @GetMapping("/edit/{id}")
	    public String editMedicine(@PathVariable("id") Integer id, Model model) {
	        Medicines medicine = medicinesService.getMedicineById(id);
	        model.addAttribute("medicine", medicine);
	        return "edit-medicine"; // New JSP page for editing (edit-medicine.jsp)
	    }

	    
	    @PostMapping("/update/{id}")
	    public String updateMedicine(@PathVariable("id") Integer id,
	                                 @ModelAttribute("medicine") Medicines updatedMedicine) {
	        medicinesService.updateMedicines(id, updatedMedicine);
	        return "redirect:/medicines";
	    }


	    @GetMapping("/delete/{id}")
	    public String deleteMedicine(@PathVariable int id) {
	        medicinesService.deleteById(id);
	        return "redirect:/medicines";
	    }
	}
