package com.practiice.work.six;
import java.util.Scanner;
/**
 * Multiplication of given number
 */

public class TaskEleven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int i = 1;
		int maxTime = 10;
		
		do {
			System.out.println(number + "x" + i + "=" + (number * i));
			i++;
		} while(i <= maxTime);
		sc.close();
	}

}
