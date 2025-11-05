package com.StatisticalSoftware.Pharmecy_Inventory.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StatisticalSoftware.Pharmecy_Inventory.Entity.User;


public interface UserRepository extends JpaRepository<User,String> {
	//The Primary key is now email, so we extend pakepository(User, String)
	Optional<User> findByMobile(String mobile);
	Optional<User> findByEmailAndPassword(String email, String password);
	Optional<User> findByEmail(String email);

}
