package com.practice.work.three;

import java.util.Scanner;

/**
 * Check temperature level
 */

public class TaskThree {

	public static void main(String[] args) {
		
Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter temperature : ");
		int temp = sc.nextInt();
		
		
		if(temp >= 50 ) {
			System.out.println("Very Hot");
		} else if(temp >= 40 ) {
			System.out.println("Hot");
		} else if(temp >= 30) {
			System.out.println("Warm");
		} else if(temp >= 20) {
			System.out.println("cool");
		} else if(temp >=10) {
			System.out.println("very cool");
		} else {
			System.out.println("Cold");
		}
		
		
		sc.close();

	}

}
