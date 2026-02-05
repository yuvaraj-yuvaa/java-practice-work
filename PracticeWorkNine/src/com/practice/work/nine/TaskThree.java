package com.practice.work.nine;
import java.util.Scanner;
/**
 * Class employee and get details from the user input
 */

class Employee {
	
	String empName;
	int empId;
	String empDepartment;
	double empSalary;
	
	
	void emplyeeDetails() {
		System.out.println("------------------");
		System.out.println("Employee name: " + empName);
		System.out.println("Employee ID: " + empId);
		System.out.println("Employee Department: " + empDepartment);
		System.out.println("Employee Salary: " + empSalary);

	}
	
}

public class TaskThree {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Employee empData = new Employee();
		
		System.out.println("Employee name: " );
		empData.empName = sc.nextLine();
		
		System.out.println("Employee id: " );
		empData.empId = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Employee department: " );
		empData.empDepartment = sc.nextLine();
		
		System.out.println("Employee salary: " );
		empData.empSalary = sc.nextDouble();
		sc.nextLine();
		
		empData.emplyeeDetails();
		
		sc.close();
	}
	

}
