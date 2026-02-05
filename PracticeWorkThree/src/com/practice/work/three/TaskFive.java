package com.practice.work.three;

import java.util.Scanner;

/**
 * Student performance system
 */

public class TaskFive {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your mark : ");
		int mark = sc.nextInt();
		
		
		if(mark >= 90 ) {
			System.out.println("Excellent performance");
		} else if(mark >= 80 ) {
			System.out.println("Very good performance");
		} else if(mark >= 70) {
			System.out.println("Good performance");
		} else if(mark >= 40) {
			System.out.println("Average performance");
		} else {
			System.out.println("Need Improvements");
		}
		
		
		sc.close();

	}

}
