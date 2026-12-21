package com.employee;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Person {
 private String name;
 private String phone;

 
 public void displaydetails() {
	 System.out.println("Name-:" + getName());
	 System.out.println("PhoneNO-:"+ getPhone());
	
 }
 
}
