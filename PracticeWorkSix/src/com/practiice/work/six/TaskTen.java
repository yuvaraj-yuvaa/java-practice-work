package com.practiice.work.six;
import java.util.Scanner;
/**
 * Print numbers 1 to 10
 */
public class TaskTen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int i = 1;
		
		do {
			System.out.println(i);
			i++;
		} while(i<=number);
		sc.close();
	}

}
