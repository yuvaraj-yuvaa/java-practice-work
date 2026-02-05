package com.task.one;
import java.util.Scanner;

// calculate the average of five numbers entered by the user.

public class TaskFifteen {

	public static void main(String[] args) {
		
Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter your first number: ");
		int firstNumber = sc.nextInt();
		
		System.out.print("Enter your second number: ");
		int secondNumber = sc.nextInt();

		
		System.out.print("Enter your third number: ");
		int thirdNumber = sc.nextInt();
		
		System.out.print("Enter your fourth number: ");
		int fourthNumber = sc.nextInt();
		
		System.out.print("Enter your fifth number: ");
		int fifthNumber = sc.nextInt();
		sc.nextLine();
		
		double result = ((firstNumber + secondNumber + thirdNumber + fourthNumber + fifthNumber)/5.0);

		
		System.out.println("Average of 5 number is :" + result);
		sc.close();

	}

}
