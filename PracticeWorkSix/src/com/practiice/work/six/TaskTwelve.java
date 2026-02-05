package com.practiice.work.six;
import java.util.Scanner;
/**
 * factorial of number
 */

public class TaskTwelve {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number = sc.nextInt();
		int i = 1;
		int factNum = 1;
		
		do {
			factNum = factNum * i;
			i++;
		} while(i <= number);
		System.out.println(number + "! = " + factNum);
		sc.close();
	}

}
