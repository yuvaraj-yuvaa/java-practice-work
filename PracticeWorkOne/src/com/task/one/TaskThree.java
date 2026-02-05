package com.task.one;
import java.util.Scanner;

//check if a number is even or odd.

public class TaskThree {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int number = sc.nextInt();
		
		if(number % 2 != 0) {
			System.out.println( number + " is odd number");
		} else {
			System.out.println( number + " is even number");
		}
		
		sc.close();
		
	}

}
