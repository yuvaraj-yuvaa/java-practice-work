package com.practice.work.four;
import java.util.Scanner;

/**
 * Print a simple pattern (right triangle of stars)
 */

public class TaskNine {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
	
		
		for(int i=1; i<=number; i++) {
			for(int j=1; j<=i; j++ ) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		sc.close();

	}

}
