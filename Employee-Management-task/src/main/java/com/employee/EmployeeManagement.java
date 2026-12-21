package com.employee;

import java.util.Scanner;

public class EmployeeManagement {
	 private EmployeeConnection connection;
	    private Scanner sc = new Scanner(System.in);

	    public EmployeeManagement(EmployeeConnection connection) {
	        this.connection = connection;
	    }

	    public void startApplication() {

	        int choice;

	        do {
	            System.out.println("Employee Management system");
	            System.out.println();
	            System.out.println("1. Insert Employee");
	            System.out.println("2. Show All Employees");
	            System.out.println("3. Update Employee");
	            System.out.println("4. Delete Employee");
	            System.out.println("5. Exit");

	            System.out.print("Enter your choice: ");
	            choice = Integer.parseInt(sc.nextLine());

	            switch (choice) {

	            case 1:
	                insertEmployee();
	                break;

	            case 2:
	                connection.showAllEmployees();
	                break;

	            case 3:
	                updateEmployee();
	                break;

	            case 4:
	                deleteEmployee();
	                break;

	            case 5:
	                System.out.println("Application Closed!");
	                break;

	            default:
	                System.out.println("Invalid choice!");
	            }

	        } while (choice != 5);
	    }

	    private void insertEmployee() {

	        Employee emp = new Employee();

	        System.out.print("Enter Name: ");
	        emp.setName(sc.nextLine());

	        System.out.print("Enter Phone: ");
	        emp.setPhone(sc.nextLine());

	        System.out.print("Enter Department: ");
	        emp.setDepartment(sc.nextLine());

	        System.out.print("Enter Salary: ");
	        emp.setSalary(Double.parseDouble(sc.nextLine()));

	        connection.insertemployee(emp);
	    }

	 
	    private void updateEmployee() {

	        Employee emp = new Employee();

	        System.out.print("Enter Employee ID: ");
	        emp.setId(Integer.parseInt(sc.nextLine()));

	        System.out.print("Enter Updated Name: ");
	        emp.setName(sc.nextLine());

	        System.out.print("Enter Updated Phone: ");
	        emp.setPhone(sc.nextLine());

	        System.out.print("Enter Updated Department: ");
	        emp.setDepartment(sc.nextLine());

	        System.out.print("Enter Updated Salary: ");
	        emp.setSalary(Double.parseDouble(sc.nextLine()));

	        connection.updateEmployee(emp);
	    }

	    private void deleteEmployee() {

	        System.out.print("Enter Employee ID to Delete: ");
	        int id = Integer.parseInt(sc.nextLine());

	        connection.deleteId(id);
	    }
}
