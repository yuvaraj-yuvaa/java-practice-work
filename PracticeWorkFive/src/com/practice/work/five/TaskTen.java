package com.practice.work.five;
import java.util.Scanner;

/**
 * print a hallow diamond star pattern
 */
public class TaskTen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        for(int i=0; i<number; i++) {
        	for(int j=0; j< number-i-1; j++) {
        		 System.out.print(" ");
        	}
        	
        	for (int k = 0; k < 2 * i + 1; k++) {
                if (k == 0 || k == 2 * i) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
        for (int i = number - 2; i >= 0; i--) {
            for (int s = 0; s < number - i - 1; s++) {
                System.out.print(" ");
            }

            for (int j = 0; j < 2 * i + 1; j++) {
                if (j == 0 || j == 2 * i) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
	}

}
