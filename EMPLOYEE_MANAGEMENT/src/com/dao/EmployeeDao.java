package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.entity.Employee;
import com.exception.somethingwentwrongException;
import com.jdbcConnection.JDBCUtil;

public class EmployeeDao {
    // database code 

    Connection con =  JDBCUtil.createConnection();
	public String insertEmployee(Employee employee)  { 
		
		
		try {
//	 Statement st= con.createStatement();
//	 st.execute("Insert into employee values('"+employee.getId()+"' , '"+employee.getName()+"' , '"+employee.getAge()+"')");
    String sql = "INSERT INTO employee VALUES (?, ?, ?)";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, employee.getId());
    ps.setString(2, employee.getName());
    ps.setFloat(3, employee.getAge());
    ps.execute();
		}
		
		catch(Exception e) {
			System.out.print("Error is there");
			e.printStackTrace();
		}
	   return "Data inserted succesfully";
	}
	
	
	public String updateEmployee(Employee employee) throws somethingwentwrongException {

	    try {

	        String sql = "UPDATE employee SET name = ?, age = ? WHERE id = ?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, employee.getName());
	        ps.setInt(2, employee.getAge());
	        ps.setInt(3, employee.getId());

	        int val = ps.executeUpdate();

	        if (val > 0) {
	            return "Updated successfully";
	        }

	        throw new somethingwentwrongException("Employee not found");

	    } catch (SQLException e) {
	        throw new somethingwentwrongException("Database error");
	    }
	}
	
	public String delete(int id ){
		try {
			String sql = "delete from employee where id = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1 , id );
			
			int val = ps.executeUpdate();
			if(val > 0) {
				return "deleted succesfully";
			}
		}
		catch( SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	
    public Employee getEmployee(int id) {
    	Employee employee = null;
    	try {
    		
    		String sql = "select * from employee where id = ? ";
			PreparedStatement ps =  con.prepareStatement(sql);
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();	
		while(rs.next()) {
			int id1 = rs.getInt("id");
			String name = 	rs.getString("name");
			int age =	rs.getInt("age");
		    employee =  new Employee( id1 ,name , age);
		}
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	return employee;
    }
    
    
    public ArrayList<Employee> getAllEmployees() {
    	Employee employee = null;
    	ArrayList<Employee> employees = new ArrayList<>();
    	try {
    		
    		String sql = "select * from employee ";
			PreparedStatement ps =  con.prepareStatement(sql);
		
			ResultSet rs = ps.executeQuery();
			
		while(rs.next()) {
			int id1 = rs.getInt("id");
			String name = 	rs.getString("name");
			int age =	rs.getInt("age");
		    employee =  new Employee( id1 ,name , age);
		    employees.add(employee); 
		}
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	return employees;
    	
    }
}
