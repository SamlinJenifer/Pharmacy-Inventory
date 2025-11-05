//package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
//import java.util.List;
//import java.util.Optional;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.StatisticalSoftware.Pharmecy_Inventory.Entity.Branches;
//import com.StatisticalSoftware.Pharmecy_Inventory.Service.BranchesService;
//@RestController
//@RequestMapping("/branches")
//public class BranchesController {
//    @Autowired
//    private BranchesService branchesService;
//    @PostMapping("/saveAll")
//    public ResponseEntity<List<Branches>> saveBranch(@RequestBody List<Branches> branch) {
//        List<Branches> saved = branchesService.saveAll(branch);
//        return ResponseEntity.ok(saved);
//    }
//    @GetMapping("/findAll")
//    public List<Branches> findAll() {
//        return branchesService.findAll();
//    }
//    @GetMapping("/findById/{id}")
//    public Optional<Branches> findById(@PathVariable int id) {
//        return branchesService.findById(id);
//    }
//    @PutMapping("/updateById/{id}")
//    public Branches updateById(@PathVariable int id, @RequestBody Branches branch) {
//        return branchesService.updateById(id, branch);
//    }
//    @DeleteMapping("/deleteById/{id}")
//    public void deleteById(@PathVariable int id) {
//        branchesService.deleteById(id);
//    }
//    @DeleteMapping("/deleteAll")
//    public void deleteAll() {
//        branchesService.deleteAll();
//    }
//}