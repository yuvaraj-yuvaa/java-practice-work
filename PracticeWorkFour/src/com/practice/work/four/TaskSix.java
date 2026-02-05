package com.practice.work.four;
import java.util.Scanner;

/**
 * Print factorial of numbers
 */
public class TaskSix {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		int factorialNum = 1;
		
		for(int i=1; i<number; i++) {
			factorialNum = factorialNum * i;
			
		}
		System.out.println("output is :" + factorialNum);
		sc.close();

	}

}
