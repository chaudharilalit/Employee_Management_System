package com.service;

import java.util.ArrayList;

import com.dao.EmployeeDao;
import com.entity.Employee;
import com.exception.somethingwentwrongException;

public class employeeService {
  // Buisness logic
   EmployeeDao dao = new EmployeeDao();
	
	public String  insertEmployee(Employee employee) {
		String msg = dao.insertEmployee( employee);
		return msg;
	}
	
	public String updateEmployee(Employee employee) throws somethingwentwrongException {
		String msg = dao.updateEmployee(employee);
		
			if(msg == null) {
				throw new somethingwentwrongException("something went wrong");
			}
	
		
		return msg;
	}
	
	public String deleteEmployee(int id ) throws somethingwentwrongException {
		String msg = dao.delete(id);
		
		if(msg == null) {
			throw new somethingwentwrongException("something went wrong");
		}
		return msg;
	}
	public Employee getEmployee(int id ) {
		return dao.getEmployee(id);
		
	}
	public ArrayList<Employee> getAll() {
		return dao.getAllEmployees();
	}
}
