package com.StatisticalSoftware.Pharmecy_Inventory.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PharmacyController {
	  @GetMapping("/pharmacy")
	    public String showApiButtons() {
	        return "pharmacy"; // maps to /WEB-INF/jsp/api-buttons.jsp
	    }
}
