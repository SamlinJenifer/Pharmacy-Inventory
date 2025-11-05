//package com.StatisticalSoftware.Pharmecy_Inventory.Controller;
//
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.StatisticalSoftware.Pharmecy_Inventory.Entity.User;
//
//import com.StatisticalSoftware.Pharmecy_Inventory.Service.UserService;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import com.StatisticalSoftware.Pharmecy_Inventory.Repository.UserRepository;
//
//@RestController
//@RequestMapping("/api/auth")
//public class UserController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private UserService userService;
//    @CrossOrigin(origins = "*")
//    @PostMapping
//    public ResponseEntity<Map<String, Object>> authenticateUser(@RequestBody Map<String, Object> request) {
//        Map<String,Object> response = new HashMap<>();
//        try {
//            String email = (String) request.get("email");
//            String password = (String) request.get("password");
//
//            if(email == null || password == null) {
//                response.put("message", "Email and Password are required");
//                response.put("success", false);
//                return ResponseEntity.badRequest().body(response);
//            }
//
//            boolean isSignup = false;
//            Object isSignupObj = request.get("isSignup");
//            if(isSignupObj instanceof Boolean) {
//                isSignup = (Boolean) isSignupObj;
//            } else if(isSignupObj instanceof String) {
//                isSignup = Boolean.parseBoolean((String) isSignupObj);
//            }
//
//            if(isSignup) {
//                // Signup
//                String firstName = (String) request.get("firstName");
//                String lastName = (String) request.get("lastName"); 
//                String mobile = (String) request.get("mobile");
//                String gender = (String) request.get("gender");
//                String location = (String) request.get("location");
//
//                if (firstName==null || lastName==null || mobile==null || gender==null || location==null) {
//                    response.put("message", "All fields are required for signup");
//                    response.put("success", false);
//                    return ResponseEntity.badRequest().body(response);
//                }
//
//                if (userRepository.existsById(email)) {
//                    response.put("message", "User already exists! Please log in.");
//                    response.put("success", false);
//                    return ResponseEntity.badRequest().body(response);
//                }
//
//                User newUser = new User();
//                newUser.setEmail(email);
//                newUser.setPassword(password);
//                newUser.setFirstName(firstName);
//                newUser.setLastName(lastName);
//                newUser.setMobile(mobile);
//                newUser.setGender(gender);
//                newUser.setLocation(location);
//                newUser.setDob(new Date());
//                userRepository.save(newUser);
//
//                response.put("message", "Signup successful! You can now log in.");
//                response.put("success", true);
//                return ResponseEntity.ok(response);
//
//            } else {
//                // Login
//                Optional<User> userOptional = userService.login(email, password);
//                if(userOptional.isPresent()) {
//                    User user = userOptional.get();
//                    response.put("message", "Login Successful! Welcome " + user.getFullName());
//                    response.put("userName", user.getFullName());
//                    response.put("success", true);
//                   return ResponseEntity.ok(response);
//                } else {
//                    response.put("message", "Invalid email or password!");
//                    response.put("success", false);
//                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//                }
//            }
//
//        } catch(Exception e) {
//            response.put("message", "Error processing request: " + e.getMessage());
//            response.put("success", false);
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//        }
//    }
//}
