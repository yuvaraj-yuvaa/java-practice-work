package com.practice.work.four;
import java.util.Scanner;

/**
 * Print count down from 10 to 1
 */

public class TaskFive {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		for( int i=number; i >= 1; i--) {
			System.out.println(i);
		}
		sc.close();
	}
	
}
