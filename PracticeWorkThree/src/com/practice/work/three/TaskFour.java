package com.practice.work.three;
import java.util.Scanner;

/**
 * Traffic Light system
 */

public class TaskFour {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a color: ");
		String color = sc.nextLine().toLowerCase();
		
		if(color.equalsIgnoreCase("red")) {
			System.out.println("Stop");
		} else if(color.equalsIgnoreCase("yellow")) {
			System.out.println("Ready");
		} else if(color.equalsIgnoreCase("green")) {
			System.out.println("Go");
		} else {
			System.out.println("Invalid Color");
		}
		sc.close();

	}

}
