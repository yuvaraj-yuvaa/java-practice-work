package com.practice.work.two;
import java.util.Scanner;

/**
 * Check if password is correct
 */

public class TaskTen {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your password : ");
		String password = sc.nextLine();
		
		String confirmPwd = "test@123";
		
		if(password.equals(confirmPwd)  ) {
			System.out.println("password is correct");
		} else  {
			System.out.println("incorrect password");
		} 
		
		sc.close();

	}

}
