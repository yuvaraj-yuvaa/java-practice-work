package com.practiice.work.six;
import java.util.Scanner;
/**
 * print digits of number
 */
public class TaskFive {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		while(number > 0) {
			int digits = number % 10;
			System.out.println(digits);
			number = number / 10;
		}

	}

}
