package com.employee.model;

import java.time.LocalDate;

// Entity class -> table ka representation, Bean, POJO 
public class Employee {
	private Integer id;
	private String name;
	private String email;
	private Double salary;
	private LocalDate dob;
	private Department department;

	public Employee(Integer id, String name, String email, Double salary, LocalDate dob) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.salary = salary;
		this.dob = dob;
	}

	public Employee(Integer id, String name, String email, Double salary, LocalDate dob, Department department) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.salary = salary;
		this.dob = dob;
		this.department = department;
	}

	public Employee(String name, String email, Double salary, LocalDate dob, Department department) {
		super();
		this.name = name;
		this.email = email;
		this.salary = salary;
		this.dob = dob;
		this.department = department;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", salary=" + salary + ", dob=" + dob
				+ ", department=" + department + "]";
	}

}
