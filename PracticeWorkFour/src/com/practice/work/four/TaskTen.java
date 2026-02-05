package com.practice.work.four;

import java.util.Scanner;

public class TaskTen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int number = sc.nextInt();
	
		
		for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 1)
                    System.out.print("0 ");
                else
                    System.out.print("1 ");
            }
            System.out.println();
        }
		
		for (int i = 1; i <= number; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
		
		 for (int i = 1; i <= number; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print(i);
	            }
	            System.out.println();
	        }
		
		
		sc.close();

	}

}
