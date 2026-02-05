package com.practiice.work.six;
import java.util.Scanner;
/**
 * reverse a number
 */

public class TaskThirteen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int reverseNum = 0;
		
		do {
			int digit = number % 10;
			reverseNum = reverseNum * 10 + digit;
			number = number/10;
			
		} while(number > 0);
		System.out.println(reverseNum);
		sc.close();
	}

}
