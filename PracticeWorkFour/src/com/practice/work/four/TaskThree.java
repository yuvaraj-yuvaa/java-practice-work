package com.practice.work.four;
import java.util.Scanner;

/**
 * Print multiplication table of 5
 */

public class TaskThree {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		for( int i=1; i<=10; i++) {
			System.out.println(i + "x" + number + " = "+ (number * i));
		}
		sc.close();
	}

}
