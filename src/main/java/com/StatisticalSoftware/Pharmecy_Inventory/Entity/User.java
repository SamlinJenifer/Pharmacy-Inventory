package com.StatisticalSoftware.Pharmecy_Inventory.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
	@Id
private String email;
	@Column(name="password",nullable=false)
	private String password;
	@Column(name="firstName",nullable=false)
	private String firstName;
	@Column(name="lastName",nullable=false)
	private String lastName;
	@Column(name="mobile",nullable=false)
	private String mobile;
	@Column(name="gender",nullable=false)
	private String gender;
	@Column(name="location",nullable=false)
	private String location;
	@Column(name="dob",nullable=false)
	private Date dob;
	public User() {
	}
	
	public User(String email, String password, String firstName, String lastName, String mobile, String gender,
			String location) {
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mobile = mobile;
		this.gender = gender;
		this.location = location;
	}

	public User(String email, String password, String firstName, String lastName, String mobile, String gender,
			String location, Date dob) {
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mobile = mobile;
		this.gender = gender;
		this.location = location;
		this.dob = dob;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getFullName() {
		return firstName+""+lastName;
	}
}
