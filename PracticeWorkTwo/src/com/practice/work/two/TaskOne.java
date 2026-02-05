package com.practice.work.two;
import java.util.Scanner;

/**
 * Check if number is positive
 */
public class TaskOne {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int number = sc.nextInt();
		
		if(number >= 0 ) {
			System.out.println(number + " is positive");
		} else {
			System.out.println(number + " is not positive");
		}
		
		sc.close();

	}

}
