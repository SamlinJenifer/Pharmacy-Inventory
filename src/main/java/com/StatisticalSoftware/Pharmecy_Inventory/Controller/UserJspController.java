package com.StatisticalSoftware.Pharmecy_Inventory.Controller;


import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.User;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.UserRepository;
import com.StatisticalSoftware.Pharmecy_Inventory.Service.UserService;

@Controller
@RequestMapping("/api/auth")
public class UserJspController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    // ✅ Handle GET requests gracefully
    @GetMapping
    public String showLoginPage() {
        return "redirect:/login.html";
    }

    @CrossOrigin(origins = "*")
    @PostMapping
    public String authenticateUser(@RequestParam String email,
                                   @RequestParam String password,
                                   @RequestParam(required = false, defaultValue = "false") boolean isSignup,
                                   @RequestParam(required = false) String firstName,
                                   @RequestParam(required = false) String lastName,
                                   @RequestParam(required = false) String mobile,
                                   @RequestParam(required = false) String gender,
                                   @RequestParam(required = false) String location,
                                   Model model) {

        try {
            if (isSignup) {
                // ---------- SIGNUP FLOW ----------
                if (firstName == null || lastName == null || mobile == null || gender == null || location == null) {
                    model.addAttribute("message", "All fields are required for signup");
                    return "error";
                }

                if (userRepository.existsById(email)) {
                    model.addAttribute("message", "User already exists! Please log in.");
                    return "errors";
                }

                User newUser = new User();
                newUser.setEmail(email);
                newUser.setPassword(password);
                newUser.setFirstName(firstName);
                newUser.setLastName(lastName);
                newUser.setMobile(mobile);
                newUser.setGender(gender);
                newUser.setLocation(location);
                newUser.setDob(new Date());
                userRepository.save(newUser);

                model.addAttribute("message", "Signup successful! Please log in.");
                return "redirect:/login.html";
            } else {
                // ---------- LOGIN FLOW ----------
                Optional<User> userOptional = userService.login(email, password);
                if (userOptional.isPresent()) {
                    User user = userOptional.get();
                    model.addAttribute("user", user);
                    model.addAttribute("message", "Welcome " + user.getFullName());
                    return "pharmacy"; // pharmacy.jsp
                } else {
                    model.addAttribute("message", "Invalid email or password!");
                    return "error"; // error.jsp
                }
            }
        } catch (Exception e) {
            model.addAttribute("message", "Error processing request: " + e.getMessage());
            return "error";
        }
    }
}
