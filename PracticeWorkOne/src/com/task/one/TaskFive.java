package com.task.one;
import java.util.Scanner;

// swap two numbers

public class TaskFive {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int firstNumber = sc.nextInt();
		System.out.println("Enter second number: ");
		int secondNumber = sc.nextInt();
		
		int res = firstNumber;
		firstNumber = secondNumber;
		secondNumber = res;
		
		System.out.println("Result is :");
		System.out.println("First number is :" + firstNumber);
		System.out.println("Second number is :" + secondNumber);
		sc.close();

	}

}
