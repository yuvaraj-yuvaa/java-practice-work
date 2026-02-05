package com.practice.work.two;

import java.util.Scanner;

/**
 * Check if student passed 
 */

public class TaskFive {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a mark : ");
		int mark = sc.nextInt();
		
		if(mark >= 35 ) {
			System.out.println(mark + " mark is pass");
		} else {
			System.out.println(mark + " mark is not pass");
		}
		
		sc.close();

	}

}
