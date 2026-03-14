package com;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) throws Exception{

        ApplicationContext context =
                new AnnotationConfigApplicationContext(DatabaseConnections.class);

        DatabaseConnections db = context.getBean(DatabaseConnections.class);
        System.out.println(db);

        EmployeeDatabaseOperations employeeDatabaseOperations =
                context.getBean(EmployeeDatabaseOperations.class);

        Scanner sc = new Scanner(System.in);

        int choice=0;

        while(choice != 5) {
        
	        System.out.println("1. Create Employee Table");
	        System.out.println("2. Insert Employee Details");
	        System.out.println("3. Show Employee Details");
	        System.out.println("4. Update Salary By Dept No");
	        System.out.println("5. Exit");
	
	        System.out.print("Enter your choice: ");
	        choice = sc.nextInt();
	        switch (choice) {
	
	            case 1:
	                employeeDatabaseOperations.createEmployeeTable();
	                break;
	
	            case 2:
	                employeeDatabaseOperations.insertEmployeeDetails();
	                break;
	
	            case 3:
	                employeeDatabaseOperations.showDetails();
	                break;
	
	            case 4:
	                employeeDatabaseOperations.updateSalaryByDeptNo();
	                break;
	            case 5:
	            	System.out.println("Exitting");
	            	System.exit(0);
	            	break;
	
	            default:
	                System.out.println("Invalid Choice");
	        }
        }

        sc.close();
    }
}