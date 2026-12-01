package com.employee;

import com.employee.controller.EmployeeController;
import com.employee.model.EmployeeDAO;
import com.employee.view.EmployeeView;

public class MainEmployeeWork {

	public static void main(String[] args) {
		EmployeeView view = new EmployeeView();
		EmployeeDAO dao = new EmployeeDAO();
		EmployeeController controller = new EmployeeController(dao, view);
		controller.run();
	}
}
