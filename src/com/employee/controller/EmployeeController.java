package com.employee.controller;

import java.time.LocalDate;
import java.util.List;

import com.employee.model.Department;
import com.employee.model.Employee;
import com.employee.model.EmployeeDAO;
import com.employee.view.EmployeeView;

public class EmployeeController {

	private EmployeeDAO dao;
	private EmployeeView view;

	public EmployeeController(EmployeeDAO dao, EmployeeView view) {
		this.dao = dao;
		this.view = view;
	}

	public void run() {
		while (true) {
			int choice = view.showMenu();
			switch (choice) {
			case 1: {
				String name = view.getEmployeeName();
				String email = view.getEmployeeEmail();
				Double salary = view.getEmployeeSalary();
				LocalDate dob = view.getEmployeeDOB();
				Department department = view.getEmployeeDepartment();
				Employee e = new Employee(name, email, salary, dob, department);
				int i = dao.save(e);
				System.out.println(i != 0 ? "success" : "Something went wrong..");
				System.out.println();
			}
				break;
			case 2: {
				List<Employee> list = dao.findAll();
				for (Employee e : list)
					System.out.println(e);
				System.out.println();
			}
				break;
			case 8:
				System.out.println("exit..");
				return;
			default:
				System.out.println("Invalid choice....");
				System.out.println();
			}
		}
	}
}
