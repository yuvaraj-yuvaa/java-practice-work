package com.practice.work.four;
import java.util.Scanner;

/**
 * sum of odd numbers between 1 to 15
 */

public class TaskSeven {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		int sum = 0;
		
		for(int i=1; i<=number; i+=2) {
			sum = sum + i;
		}
		
		System.out.println("output is :" + sum);
		sc.close();
		

	}

}
