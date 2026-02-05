package com.task.one;
import java.util.Scanner;

// find the largest of three numbers.

public class TaskEight {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int firstNumber = sc.nextInt();
		System.out.println("Enter second number: ");
		int secondNumber = sc.nextInt();
		System.out.println("Enter third number: ");
		int thirdNumber = sc.nextInt();
		 
		if(firstNumber >= secondNumber && firstNumber >= thirdNumber) {
			System.out.println( firstNumber + " is largest number ");
		} else if(secondNumber >= firstNumber && secondNumber >= thirdNumber) {
			System.out.println( secondNumber + " is largest number ");
		} else {
			System.out.println( thirdNumber + " is largest number ");
		}
		
		sc.close();

	}

}
