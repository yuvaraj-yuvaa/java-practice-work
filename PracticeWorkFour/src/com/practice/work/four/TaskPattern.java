package com.practice.work.four;
import java.util.Scanner;


public class TaskPattern {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter rows number: ");
		 int rows = sc.nextInt();
		 
		 System.out.print("Enter cols number: ");
		 int cols = sc.nextInt();

	        for (int i = 1; i <= rows; i++) {           // Loop for rows
	            for (int j = 1; j <= cols; j++) {       // Loop for columns
	                // Print star at border, space inside
	                if (i == 1 || i == rows || j == 1 || j == cols) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print("  ");          // space inside
	                }
	            }
	            System.out.println();                    // Move to next row
	        }
	        sc.close();
	}

}
