package com.practice.work.four;
import java.util.Scanner;

/**
 * reverse a string
 */

public class TaskEight {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your input: ");
		String data = sc.nextLine();
		
		String res = "";
		
		
		for(int i=data.length() - 1; i>=0; i--) {
			res = res+data.charAt(i);
		}
		
		System.out.println("output is :" + res);
		sc.close();
		

	}

}
