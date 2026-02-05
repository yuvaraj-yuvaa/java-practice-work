package com.practice.work.five;
import java.util.Scanner;

/**
 * hallow number square pattern
 */

public class TaskEleven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        for(int i=1; i<= number; i++) {
        	for(int j=1; j<=number; j++) {
        		if(i == 1  ||  i == number  ||  j == 1  ||  j == number) {
        			System.out.print(i + " ");
        		} else {
        			System.out.print("  ");
        		}
        		
        	}
        	System.out.println();
        }
        sc.close();
	}

}
