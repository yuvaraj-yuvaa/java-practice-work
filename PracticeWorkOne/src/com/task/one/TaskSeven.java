package com.task.one;
import java.util.Scanner;

// find the largest of two numbers

public class TaskSeven {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int firstNumber = sc.nextInt();
		System.out.println("Enter second number: ");
		int secondNumber = sc.nextInt();
		
		if(firstNumber > secondNumber) {
			System.out.println( firstNumber + "is largest number ");
		} else {
			System.out.println( secondNumber + " is largest number ");
		}
		sc.close();

	}

}
