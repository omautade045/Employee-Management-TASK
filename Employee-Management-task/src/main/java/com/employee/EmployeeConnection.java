package com.employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class EmployeeConnection {
	private static String driverclass= "com.mysql.cj.jdbc.Driver";
	private static String databaseurl="jdbc:mysql://localhost:3306";
	private static String databasename="/employeetask";
	private String username = "root";
	private String password="omiiiiii@8788";
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private PreparedStatement preparedStatement=null;
	
	
	public EmployeeConnection() {
		
	}
	
	public void openconnection() {
		try {
			Class.forName(driverclass);
			connection = DriverManager.getConnection(
	                 databaseurl+databasename,
	                 username,
	                 password
	         );

	         System.out.println("Connection established!");
	 
			
		}catch (SQLException e) {
				System.out.println(e);		

		}catch (ClassNotFoundException e) {
			System.out.println(e);
		}
	}
	
	
	
	public void closeconnection() {
		try {
			if(statement!=null)
				statement.close();
			if(connection!=null)
				connection.close();
			if(resultSet!=null)
				resultSet.close();
			
		}catch (SQLException e) {
			System.out.println(e);
		}catch (NullPointerException e) {
			System.out.println(e);
		}
		
		System.out.println("Database Connection closed...");
	}
	
	
	public void insertemployee(Employee emp) {
		String query="INSERT INTO EmployeeData1 "
                + "(name, phone, department, salary) "
                + "VALUES (?, ?, ?, ?)";
		
		try {	
			openconnection();
			preparedStatement=connection.prepareStatement(query);
			
			preparedStatement.setString(1, emp.getName());
			preparedStatement.setString(2, emp.getPhone());
			preparedStatement.setString(3, emp.getDepartment());
			preparedStatement.setDouble(4, emp.getSalary());
			
			int row = preparedStatement.executeUpdate();
			
			if(row>0) {
				System.out.println("Employee inserted successfully....");
			}
			
			preparedStatement.close();
			
					
		}catch (SQLException e) {
			System.out.println(e);
		}finally {
			closeconnection();
		}
	}
	
	public void showAllEmployees() {

	    try {
	        openconnection();

	        String query = "SELECT * FROM EmployeeData1";

	        PreparedStatement ps = connection.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Employee emp = new Employee();

	            emp.setId(rs.getInt("id"));
	            emp.setName(rs.getString("name"));
	            emp.setPhone(rs.getString("phone"));
	            emp.setDepartment(rs.getString("department"));
	            emp.setSalary(rs.getDouble("salary"));

	            System.out.println("----------------------");

	            emp.displaydetails();
	        }

	        rs.close();
	        ps.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        closeconnection();
	    }
	}
	
	
	public void updateEmployee(Employee emp) {

	    try {
	        openconnection();

	        String query = "UPDATE EmployeeData1 SET name=?, phone=?, department=?, salary=? WHERE id=?";

	        PreparedStatement ps = connection.prepareStatement(query);

	        ps.setString(1, emp.getName());
	        ps.setString(2, emp.getPhone());
	        ps.setString(3, emp.getDepartment());
	        ps.setDouble(4, emp.getSalary());
	        ps.setInt(5, emp.getId());

	        int result = ps.executeUpdate();

	        if (result > 0) {
	            System.out.println("Employee updated successfully!");
	        } else {
	            System.out.println("Employee ID not found!");
	        }

	        ps.close();

	    } catch (SQLException e) {
	    	System.out.println(e);
	    } finally {
	        closeconnection();
	    }
	}
	
	public void deleteId(int id) {
		try {
			openconnection();
			String query="delete from EmployeeData1 where id=?";
	        PreparedStatement ps = connection.prepareStatement(query);
	        ps.setInt(1, id);
	        
	        int row=ps.executeUpdate();
	        
	        if(row>0) {
	        	System.out.println("Employee deleted...");
	        }else {
	        System.out.println("Employee ID not Found...");
	        }
	        
	        
			
		}catch (SQLException e) {
			System.out.println(e);
		}finally {
			closeconnection();
		}
	}
}
