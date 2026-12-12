package com.jdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;


public class JDBCUtil {
 // connections
   private static final	String url ="jdbc:mysql://localhost:3306/student";
   private static final	String username = "root";
   private static final	String password = "Lalit@100";
	
	public static Connection createConnection() {
		Connection con = null ;
	
	  try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con =  DriverManager.getConnection(url , username , password);
		
	  }
	  catch (Exception e) {
		System.out.print("error occured");
		e.printStackTrace();
	  }	
	  return con;
	}
}
