package com.practice.work.three;

import java.util.Scanner;

/**
 * Check number is positive and also check if it’s even 
 */

public class TaskSeven {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int number = sc.nextInt();
		
		if(number > 0 ) { 
			if(number % 2 == 0) {
				System.out.println(number + " is positive and even");
			} else {
				System.out.println(number + " is positive and odd");
			}
			
		} else if(number < 0) {
			System.out.println(number + " is not valid");
		} else {
			System.out.println("Invaid input");
		}
		
		sc.close();

	}

}
