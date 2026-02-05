package com.task.one;
import java.util.Scanner;

//add two numbers input by the user.

public class TaskTwo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter your first number: ");
		int firstNumber = sc.nextInt();
		
		System.out.print("Enter your second number: ");
		int secondNumber = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Result of addtion is :" + (firstNumber + secondNumber));
		sc.close();

	}

}
