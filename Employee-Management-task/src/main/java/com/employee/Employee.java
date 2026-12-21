package com.employee;
import lombok.Getter;

import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends Person {

	private int id;
	private String department;
	private double salary;
	
	@Override
	public void displaydetails() {
		System.out.println("ID-:" + getId());
		
		super.displaydetails();
		
		System.out.println("Department-:" + getDepartment());
		
		System.out.println("Salary-:" + getSalary());
			
		
	}
	
	
}
