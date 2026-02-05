package com.practice.work.three;

import java.util.Scanner;

/**
 * Check Student Pass/Fail in two subjects
 */

public class TaskEight {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your mark in subject 1: ");
		int subjectOne = sc.nextInt();
		
		System.out.println("Enter your mark in subject 2: ");
		int subjectTwo = sc.nextInt();
		
		
		if(subjectOne >= 35) {
			System.out.println("Subject one pass");
		} else  {
			System.out.println("Subject one fail");
		}  
		
		if(subjectTwo >= 35) {
			System.out.println("Subject two pass");
		} else {
			System.out.println("Subject two fail");
		}
		
		
		sc.close();

	}

}
