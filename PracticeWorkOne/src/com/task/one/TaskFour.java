package com.task.one;
import java.util.Scanner;

//find the sum of three numbers.

public class TaskFour {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int firstNumber = sc.nextInt();
		System.out.println("Enter second number: ");
		int secondNumber = sc.nextInt();
		System.out.println("Enter third number: ");
		int thirdNumber = sc.nextInt();
		
		
		int result = firstNumber + secondNumber + thirdNumber;
		
		System.out.println("Result of addtion three number = " + result );
		sc.close();

	}

}
