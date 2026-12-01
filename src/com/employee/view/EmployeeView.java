package com.employee.view;

import java.time.LocalDate;
import java.util.Scanner;

import com.employee.model.Department;

public class EmployeeView {
	private Scanner sc = new Scanner(System.in);

	public int showMenu() {
		System.out.println("Enter 1 for register new Employee");
		System.out.println("Enter 2 for read all employees");
		System.out.println("Enter 3 for read single employee");
		System.out.println("Enter 4 for update");
		System.out.println("Enter 5 for delete");
		System.out.println("Enter 6 for sort by salary");
		System.out.println("Enter 7 for search");
		System.out.println("Enter 8 for exit...");
		System.out.println("=================================");
		return sc.nextInt();
	}

	public String getEmployeeName() {
		sc.nextLine();
		System.out.println("Enter name : ");
		return sc.nextLine();
	}

	public String getEmployeeEmail() {
		System.out.println("Enter email : ");
		return sc.nextLine();
	}

	public Double getEmployeeSalary() {
		System.out.println("Enter salary : ");
		return sc.nextDouble();
	}

	public Department getEmployeeDepartment() {
		System.out.println("Enter 1 for IT");
		System.out.println("Enter 2 for Sales");
		System.out.println("Enter 3 for Marketing");
		System.out.println("Enter 4 for Hr");
		System.out.println("Enter 5 for Finance");
		Department dp = null;
		int ch = sc.nextInt();
		switch (ch) {
		case 1:
			dp = Department.IT;
			break;
		case 2:
			dp = Department.SALES;
			break;
		case 3:
			dp = Department.MARKETING;
			break;
		case 4:
			dp = Department.HR;
			break;
		case 5:
			dp = Department.FINANCE;
			break;
		}

		return dp;
	}

	public LocalDate getEmployeeDOB() {
		System.out.println("Enter Date of DOB : ");
		int date = sc.nextInt();
		System.out.println("Enter Month of DOB : ");
		int month = sc.nextInt();
		System.out.println("Enter Year of DOB : ");
		int year = sc.nextInt();
		return LocalDate.of(year, month, date);
	}

}
