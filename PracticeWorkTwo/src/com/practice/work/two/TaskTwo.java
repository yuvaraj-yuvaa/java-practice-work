package com.practice.work.two;
import java.util.Scanner;

/**
 * Check if person is an adult
 */

public class TaskTwo {

	public static void main(String[] args) {
		
Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		
		if(age >= 20 ) {
			System.out.println(age + " you're adult ");
		} else {
			System.out.println(age + " you're not adult");
		}
		
		sc.close();

	}

}
