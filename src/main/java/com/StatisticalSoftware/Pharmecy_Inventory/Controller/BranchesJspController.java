package com.StatisticalSoftware.Pharmecy_Inventory.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Branches;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.BranchesService;



@Controller
@RequestMapping("/branches")
public class BranchesJspController {

    @Autowired
    private BranchesService branchesService;

    @GetMapping
    public String listBranches(Model model) {
        model.addAttribute("branch", new Branches());
        model.addAttribute("branches", branchesService.findAll());
        return "branches"; // branches.jsp
    }

    @PostMapping("/save")
    public String saveBranch(@ModelAttribute("branch") Branches branch) {
        branchesService.save(branch);
        return "redirect:/branches";
    }

    // handle GET /save gracefully
    @GetMapping("/save")
    public String redirectToForm() {
        return "redirect:/branches";
    }

//    @GetMapping("/edit/{id}")
//    public String editBranch(@PathVariable int id, Model model) {
//        Branches branch = branchesService.findById(id).orElse(new Branches());
//        model.addAttribute("branch", branch);
//        model.addAttribute("branches", branchesService.findAll());
//        return "branches";
//    }
//   
 
        @GetMapping("/edit/{id}")
        public String showEditForm(@PathVariable("id") int id, Model model) {
            Branches branch = branchesService.getBranchById(id);
            model.addAttribute("branch", branch);
            return "editBranch"; // JSP page name
        }

        @PostMapping("/update/{id}")
        public String updateBranch(@PathVariable("id") int id, @ModelAttribute("branch") Branches updatedBranch) {
            branchesService.updateBranch(id, updatedBranch);
            return "redirect:/branches"; // Redirect to list page after update
        }
      
    @GetMapping("/delete/{id}")
    public String deleteBranch(@PathVariable int id) {
        branchesService.deleteById(id);
        return "redirect:/branches";
    }
}
