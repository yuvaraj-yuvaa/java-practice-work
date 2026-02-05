package com.practice.work.three;

import java.util.Scanner;

/**
 * Check login with correct username and password
 */

public class TaskTen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your user name : ");
		String name = sc.nextLine();
		
		System.out.println("Enter your password : ");
		String password = sc.nextLine();
		
		String confirmName = "Yuvaraj";
		String confirmPwd = "Test@123";
		
		if(name.equals(confirmName)) {
			 if(password.equals(confirmPwd)  ) {
				 System.out.println("password is matched and login successful");
			 } else {
				 System.out.println("incorrect password"); 
			 }
		} else {
			System.out.println("incorrect username");
		}
		
		sc.close();


	}

}
