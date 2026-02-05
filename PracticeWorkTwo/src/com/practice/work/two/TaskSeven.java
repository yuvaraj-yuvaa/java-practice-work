package com.practice.work.two;

import java.util.Scanner;

/**
 * Check user can vote
 */

public class TaskSeven {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		
		if(age >= 18 ) {
			System.out.println(age + " is eligible for vote");
		} else {
			System.out.println(age + " is not eligible for vote");
		}
		
		sc.close();

	}

}
