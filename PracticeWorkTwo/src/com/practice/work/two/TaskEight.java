package com.practice.work.two;

import java.util.Scanner;

/**
 * Find the greater of two number
 */

public class TaskEight {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number : ");
		int firstNumber = sc.nextInt();
		
		System.out.println("Enter second number : ");
		int secodNumber = sc.nextInt();
		
		if(firstNumber > secodNumber ) {
			System.out.println(firstNumber + " is largest number");
		} else {
			System.out.println(secodNumber + " is largest number");
		}
		
		sc.close();

	}

}
