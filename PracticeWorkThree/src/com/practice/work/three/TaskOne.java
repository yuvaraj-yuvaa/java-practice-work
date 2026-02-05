package com.practice.work.three;
import java.util.Scanner;

/**
 * Grade system
 */

public class TaskOne {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your mark : ");
		int mark = sc.nextInt();
		
		
		if(mark >= 90 ) {
			System.out.println("Grade A");
		} else if(mark >= 80 ) {
			System.out.println("Grade B");
		} else if(mark >= 70) {
			System.out.println("Grade C");
		} else if(mark >= 60) {
			System.out.println("Grade D");
		} else if(mark >= 40) {
			System.out.println("Grade E");
		} else {
			System.out.println("Not Pass");
		}
		
		
		sc.close();

	}

}
