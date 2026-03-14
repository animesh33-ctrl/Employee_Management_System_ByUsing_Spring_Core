package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDatabaseOperations {
	
	@Autowired
	DatabaseConnections databaseConnections;
	
	@Autowired
	@Qualifier("scannerBean1")
	Scanner scanner;
	
	public void insertEmployeeDetails() {
		Connection connection = databaseConnections.mysqlDbConnection();
		System.out.println("Connection Established...");
		String query = "INSERT INTO EMPLOYEE(name,salary,deptno) VALUES ("
				+"?,?,?"
				+ ")";
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			System.out.print("Enter Name : ");
			String name = scanner.nextLine();
			
			System.out.print("Enter Salary : ");
			double salary = Double.parseDouble(scanner.nextLine());
			
			System.out.print("Enter Deptno : ");
			int deptno = Integer.parseInt(scanner.nextLine());
			
			statement.setString(1, name);
			statement.setDouble(2, salary);
			statement.setInt(3, deptno);
			
			int rows = statement.executeUpdate();
			System.out.println(rows +" rows affected");
			statement.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		databaseConnections.closeConnection(connection);
	}
	
	public void createEmployeeTable() {
		Connection connection = databaseConnections.mysqlDbConnection();

		String query = "CREATE TABLE IF NOT EXISTS employee  ("
				+ "id int PRIMARY KEY AUTO_INCREMENT,"
				+ "name varchar(25),"
				+ "salary double,"
				+ "deptno int"
				+")";
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			int rows = statement.executeUpdate();
			System.out.println(rows +" rows affected");
			System.out.println("Table created successfully");
			statement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}		
		databaseConnections.closeConnection(connection);
	}
	
	public void showDetails() {
		Connection connection = databaseConnections.mysqlDbConnection();
		
		String query = "SELECT * FROM EMPLOYEE";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultSet = preparedStatement.executeQuery();

	        while (resultSet.next()) {
	            int id = resultSet.getInt("id");
	            String name = resultSet.getString("name");
	            double salary = resultSet.getDouble("salary");
	            int deptno = resultSet.getInt("deptno");

	            System.out.println("ID: " + id);
	            System.out.println("Name: " + name);
	            System.out.println("Salary: " + salary);
	            System.out.println("Dept No: " + deptno);
	            System.out.println("-----------------------");
	        }

	        resultSet.close();
			preparedStatement.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
		databaseConnections.closeConnection(connection);
	}
	public void getEmployeeUsingId() {
		Connection connection = databaseConnections.mysqlDbConnection();
		String query = "SELECT * FROM EMPLOYEE WHERE id = ?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.print("Enter id : ");
			int id1 = scanner.nextInt();
			preparedStatement.setInt(1, id1);
			ResultSet res = preparedStatement.executeQuery();
			while(res.next()) {
				int id = res.getInt("id");
	            String name = res.getString("name");
	            double salary = res.getDouble("salary");
	            int deptno = res.getInt("deptno");

	            System.out.println("ID: " + id);
	            System.out.println("Name: " + name);
	            System.out.println("Salary: " + salary);
	            System.out.println("Dept No: " + deptno);
	            System.out.println("-----------------------");
			}
			preparedStatement.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		databaseConnections.closeConnection(connection);
	}
	public void updateSalaryByDeptNo() {
		Connection connection = databaseConnections.mysqlDbConnection();
		String query = "UPDATE EMPLOYEE SET salary=? WHERE deptno = ?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.print("Enter salary : ");
			double salary = scanner.nextDouble();
			System.out.print("Enter deptno : ");
			int deptno = scanner.nextInt();
			preparedStatement.setDouble(1, salary);
			preparedStatement.setInt(2, deptno);
			
			int rows = preparedStatement.executeUpdate();
			System.out.println(rows +" rows affected");
			System.out.println("SUCCESSFULLY UPDATED!!");
			preparedStatement.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		databaseConnections.closeConnection(connection);
	}
	
	public void deleteById() {
		Connection connection = databaseConnections.mysqlDbConnection();
		String query = "DELETE FROM EMPLOYEE WHERE id = ?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.print("Enter the id : ");
			int id1 = scanner.nextInt();
			preparedStatement.setInt(1, id1);
			
			int rows = preparedStatement.executeUpdate();
			System.out.println(rows +" rows affected");
			System.out.println("SUCCESSFULLY DELETED!!");
			preparedStatement.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		databaseConnections.closeConnection(connection);
	}
	
}
