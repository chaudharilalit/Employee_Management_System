package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.employeeController;
import com.entity.Employee;
import com.exception.somethingwentwrongException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        employeeController ec = new employeeController();

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       EMPLOYEE MANAGEMENT");
            System.out.println("====================================");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search By ID");
            System.out.println("5. Get All Employees");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Employee Age: ");
                    int age = sc.nextInt();

                    Employee emp1 = new Employee(id, name, age);

                    String insertMsg = ec.insertEmployee(emp1);
                    System.out.println(insertMsg);
                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int updateAge = sc.nextInt();

                    Employee emp2 = new Employee(updateId, updateName, updateAge);

				String updateMsg;
				try {
					updateMsg = ec.updateEmployee(emp2);
					   System.out.println(updateMsg);
				} catch (somethingwentwrongException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                 
                    break;

                case 3:

                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

				String deleteMsg;
				try {
					deleteMsg = ec.deleteEmployee(deleteId);
			    	 System.out.println(deleteMsg);
				} catch (somethingwentwrongException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                   
                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee emp = ec.getEmployee(searchId);

                    if (emp != null) {
                        System.out.println("\nEmployee Details");
                        System.out.println("-------------------------");
                        System.out.println("ID   : " + emp.getId());
                        System.out.println("Name : " + emp.getName());
                        System.out.println("Age  : " + emp.getAge());
                    } else {
                        System.out.println("Employee Not Found.");
                    }

                    break;

                case 5:

                    ArrayList<Employee> list = ec.getAll();

                    if (list.isEmpty()) {
                        System.out.println("No Employees Found.");
                    } else {

                        System.out.println("\n---------------------------------------");
                        System.out.printf("%-10s %-20s %-10s%n", "ID", "NAME", "AGE");
                        System.out.println("---------------------------------------");

                        for (Employee e : list) {
                            System.out.printf("%-10d %-20s %-10d%n",
                                    e.getId(),
                                    e.getName(),
                                    e.getAge());
                        }

                        System.out.println("---------------------------------------");
                    }

                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
        }
    }
}