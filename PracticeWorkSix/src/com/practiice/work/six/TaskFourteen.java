package com.practiice.work.six;
import java.util.Scanner;
/**
 * Fibonacci series
 */

public class TaskFourteen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		int a = 0;
		int b = 1;
		int count = 1;
		
		do {
			int next = a+b;
			System.out.print(next + " ");
			a=b;
			b=next;
			count++;
			
		} while(count <= number);

	}

}
