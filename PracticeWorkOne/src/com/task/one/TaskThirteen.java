package com.task.one;
import java.util.Scanner;

// check whether a number is positive, negative, or zero.

public class TaskThirteen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number : ");
		int number = sc.nextInt();
		
		if(number > 0) {
			System.out.println(number + " is positive number");
		} else if(number < 0 ) {
			System.out.println(number + " is negative number");
		} else {
			System.out.println("zero");
		}
		
		sc.close();
	}

}
