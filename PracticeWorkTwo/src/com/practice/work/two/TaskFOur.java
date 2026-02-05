package com.practice.work.two;

import java.util.Scanner;

/**
 * Check if the temperature is above normal
 */
public class TaskFOur {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter temperature : ");
		double temp = sc.nextInt();
		
		if(temp > 37 ) {
			System.out.println(temp + "  temperature is above normal");
		} else {
			System.out.println(temp + "  temperature is normal");
		}
		
		sc.close();

	}

}
