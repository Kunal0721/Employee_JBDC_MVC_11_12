package com.employee.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import com.employee.util.DBUtil;

// DAO -> Data Accessing Object layer
public class EmployeeDAO {

	public int save(Employee e) {
		int i = 0;
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement pst = con.prepareStatement(
					"insert into employee(name, email, salary, dob, department) values (?, ?, ?, ?, ?)");

			pst.setString(1, e.getName());
			pst.setString(2, e.getEmail());
			pst.setDouble(3, e.getSalary());
			pst.setDate(4, Date.valueOf(e.getDob()));
			pst.setString(5, e.getDepartment().toString());

			i = pst.executeUpdate();

		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		return i;
	}

	public List<Employee> findAll() {
		List<Employee> list = new LinkedList<Employee>();
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement pst = con.prepareStatement("select * from employee");
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				Employee e = new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
						rs.getDouble("salary"), rs.getDate("dob").toLocalDate(),
						Department.valueOf(rs.getString("department")));
				list.add(e);
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		return list;
	}
}
