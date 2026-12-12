package com.controller;

import java.util.ArrayList;

import com.entity.Employee;
import com.exception.somethingwentwrongException;
import com.service.employeeService;

public class employeeController {
  // handelling
	
   employeeService es = new employeeService();
   
   public String insertEmployee(Employee employee) {
	   return es.insertEmployee(employee);
	  
   }
   
   public String updateEmployee(Employee employee) throws somethingwentwrongException {
	   return  es.updateEmployee(employee);
   }
   
   public String deleteEmployee(int id ) throws somethingwentwrongException {
	   return es.deleteEmployee(id);
   }
   public Employee getEmployee(int id ) {
	   return es.getEmployee(id);
   }
   public ArrayList<Employee> getAll() {
	   return es.getAll();
   }
}
