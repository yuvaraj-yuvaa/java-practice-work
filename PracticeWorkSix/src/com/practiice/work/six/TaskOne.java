package com.practiice.work.six;
import java.util.Scanner;
/**
 * even numbers from 2 to 20
 */

public class TaskOne {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();

		int i = 2;
		
		while(i <= number) {
			if(i % 2 == 0) {
				System.out.println(i);
			}
			i++;
		}
		sc.close();

	}

}
