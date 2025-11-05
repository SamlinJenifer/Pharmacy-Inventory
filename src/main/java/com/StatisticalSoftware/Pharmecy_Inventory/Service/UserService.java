package com.StatisticalSoftware.Pharmecy_Inventory.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.StatisticalSoftware.Pharmecy_Inventory.Entity.User;
import com.StatisticalSoftware.Pharmecy_Inventory.Repository.UserRepository;




@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	//Sign-Up
	public String signup(User user) {

	//Check if a user with the given email already exists
if(userRepository.existsById(user.getEmail()))
{
	return "User Already Exists";
	}
	userRepository.save(user);
	return "User Signed Up Successfully!";
}
	//Login
	public Optional<User> login(String email, String password) {
	Optional<User> userOptional=userRepository.findById(email);
	if(userOptional.isPresent()&&userOptional.get().getPassword().equals(password)) {
		return userOptional; 
	}
	return Optional.empty();
	}
}
