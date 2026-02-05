package com.practice.work.five;

import java.util.Scanner;

/**
 * Hallow inverted right triangle using stars
 */

public class TaskSeven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		for(int i=1; i<=number; i++) {
			for(int j=1; j<=number-i+1; j++) {
				if(i == 1 || j == 1 || j == number-i + 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		
		sc.close();
	}

}
