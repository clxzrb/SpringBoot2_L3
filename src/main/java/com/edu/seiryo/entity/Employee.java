package com.edu.seiryo.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class Employee {
	private Integer id;
	private String lastName;
	private String email;
	//1 male, 0 female
	private Integer gender;
	private Integer department;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date birth;
	
	private Department eDepartment;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getGender() {
		return gender;
	}

	public void setGender(Integer gender) {
		this.gender = gender;
	}

	public Integer getDepartment() {
		return department;
	}

	public void setDepartment(Integer department) {
		this.department = department;
	}

	public Date getBirth() {
		return birth;
	}

	public void setBirth(Date birth) {
		this.birth = birth;
	}

	public Department geteDepartment() {
		return eDepartment;
	}

	public void seteDepartment(Department eDepartment) {
		this.eDepartment = eDepartment;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(Integer id, String lastName, String email, Integer gender, Integer department, Date birth,
			Department eDepartment) {
		super();
		this.id = id;
		this.lastName = lastName;
		this.email = email;
		this.gender = gender;
		this.department = department;
		this.birth = birth;
		this.eDepartment = eDepartment;
	}

	public Employee(String lastName, String email, Integer gender, Integer department, Date birth,
			Department eDepartment) {
		super();
		this.lastName = lastName;
		this.email = email;
		this.gender = gender;
		this.department = department;
		this.birth = birth;
		this.eDepartment = eDepartment;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", lastName=" + lastName + ", email=" + email + ", gender=" + gender
				+ ", department=" + department + ", birth=" + birth + ", eDepartment=" + eDepartment + "]";
	}
	
}
