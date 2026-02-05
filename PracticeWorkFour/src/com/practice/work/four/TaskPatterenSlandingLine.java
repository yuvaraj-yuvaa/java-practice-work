package com.practice.work.four;
import java.util.Scanner;

/**
 * Pattern For SlantingLine
 */

public class TaskPatterenSlandingLine {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		 System.out.print("Enter rows number: ");
		 int number = sc.nextInt();

	        for (int i = number; i >= 1; i--) {           
	            for (int j = 1; j < i; j++) {       
	            	System.out.print(" "); 
	            }
	            System.out.println("*");                
	        }
	        sc.close();

	}

}
