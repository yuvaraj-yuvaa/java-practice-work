package com.practiice.work.six;
import java.util.Scanner;
/**
 * Factorial of number
 */

public class TaskFour {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int i = 1;
		int factNum = 1;
		
		while(i<=number) {
			factNum = factNum * i;
			System.out.println( factNum);
			i++;
		}
		System.out.println(number + "! = " + factNum);
		sc.close();
	}

}
