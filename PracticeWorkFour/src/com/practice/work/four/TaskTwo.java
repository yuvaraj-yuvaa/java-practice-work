package com.practice.work.four;
import java.util.Scanner;

/**
 * Sum of even numbers between 1 to 20
 */

public class TaskTwo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		int sum = 0;
		
		for (int i=0; i <= number; i += 2) {
			sum += i;
			System.out.println(i);
		}
		System.out.println("Sum of even numbers from 1 to " + number + " = " + sum);
		sc.close();
		

	}

}
