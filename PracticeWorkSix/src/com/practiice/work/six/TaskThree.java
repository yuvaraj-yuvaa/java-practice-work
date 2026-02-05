package com.practiice.work.six;
import java.util.Scanner;
/**
 * multiplication table of number
 */

public class TaskThree {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int i = 1;
		int maxTimes = 10;
		
		while(i <= maxTimes) {
			System.out.println(number + " x " + i + " = " + (number * i));
			i++;
		}

	}

}
