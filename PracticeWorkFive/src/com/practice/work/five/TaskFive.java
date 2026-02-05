package com.practice.work.five;

import java.util.Scanner;

/**
 * Reverse number triangle
 */

public class TaskFive {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		for(int i=1; i<=number; i++) {
			for(int j=1; j<=number-i+1; j++) {
				System.out.print(number-i-j+2);
			}
			System.out.println("");
		}
		sc.close();

	}

}
