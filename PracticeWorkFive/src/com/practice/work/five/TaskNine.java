package com.practice.work.five;

import java.util.Scanner;

/**
 * Hallow inverted pyramid start pattern 
 */

public class TaskNine {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
//		for(int i=1; i<=number; i++) {
//			for(int j=1; j<i; j++) {
//				System.out.print(" ");
//			}
//			
//			for(int k=1; k<= 2*(number-i)+1; k++ ) {
//				if(i == 1 || k == 1 || k == 2*(number-i)+1) {
//					System.out.print("*");
//				} else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
	//	}
		int i = 1;
		int j = 1;
		
		while(i <= number) {
			j = j * i;
			System.out.println(j);
			i++;
		}
		sc.close();

	}

}
