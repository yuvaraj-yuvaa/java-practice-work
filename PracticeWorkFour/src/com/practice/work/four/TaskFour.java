package com.practice.work.four;
import java.util.Scanner;

/**
 * Print square of number from 1 to 20
 */

public class TaskFour {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		for(int i=1; i <= number; i++) {
			System.out.println("square of " + i + " is " + (i * i));
		}
		sc.close();
	}

}
