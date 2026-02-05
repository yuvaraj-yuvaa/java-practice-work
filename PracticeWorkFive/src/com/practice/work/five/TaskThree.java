package com.practice.work.five;

import java.util.Scanner;

/**
 * Number pyramid (1-n):
 */

public class TaskThree {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		for(int i=1; i <= number; i++) {
			for(int j=1; j <= number - i; j++) {
				System.out.print(" ");
			}
			for(int k=1; k <= i; k++) {
				System.out.print(k+" ");
			}
			System.out.println();
		}
		sc.close();
	}

}
