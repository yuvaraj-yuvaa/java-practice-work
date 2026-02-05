package com.task.one;
import java.util.Scanner;

// find the square and cube of a number.

public class TaskTen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number: ");
		int number = sc.nextInt();
		
		int square = number * number;
		int cube = number * number * number;
		
		System.out.println("square value is : " + square);
		System.out.println("cube value is : " + cube);
		sc.close();

	}

}
