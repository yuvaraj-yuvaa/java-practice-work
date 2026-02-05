package com.practiice.work.six;
import java.util.Scanner;
/**
 * sum of first n natural numbers
 */

public class TaskTwo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		
		int sum = 0;
		int i = 1;
		
		while(i <= number) {
			sum = sum + i;
			System.out.println(sum);
			i++;
		}
		System.out.println(sum);
		sc.close();
	}

}
