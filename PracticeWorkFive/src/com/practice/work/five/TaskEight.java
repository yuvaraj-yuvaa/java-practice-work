package com.practice.work.five;
import java.util.Scanner;

/**
 * Hallow pyramid start pattern 
 */

public class TaskEight {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		for(int i=1; i<=number; i++) {
			for (int s = 1; s <= number - i; s++) {
                System.out.print(" ");
            }
			for(int j=1; j<= 2*i-1; j++) {
				if(i == number || j == 1 || j == 2*i - 1) {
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
