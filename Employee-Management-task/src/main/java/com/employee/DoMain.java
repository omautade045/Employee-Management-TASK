package com.employee;

public class DoMain {
public static void main(String[] args) {


    EmployeeConnection connection = new EmployeeConnection();

    EmployeeManagement management = new EmployeeManagement(connection);

    management.startApplication();
	

}
}
