package com.practiice.work.six;
import java.util.Scanner;
/**
 * Sum of digits of number
 */

public class TaskNine {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		int sum = 0;
		
		while(number > 0) {
			int digits = number % 10;
			sum = sum + digits;
			number = number / 10;
			
		}
		System.out.println(sum);

	}

}
