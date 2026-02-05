package com.practice.work.five;
import java.util.Scanner;

/**
 * Square pattern of stars
 */

public class TaskTwo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		for(int i=1; i<=number; i++) {
			for(int j=1; j<=number; j++ ) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
		sc.close();
	}

}
