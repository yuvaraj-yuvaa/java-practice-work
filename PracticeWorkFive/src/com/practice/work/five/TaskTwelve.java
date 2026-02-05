package com.practice.work.five;
import java.util.Scanner;

/**
 * right aligned triangle pattern 
 */

public class TaskTwelve {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        for (int i = 1; i <= number; i++) {
            for (int s = 1; s <= number - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                if (i == 1 || i == 2 || i == number) {
                    System.out.print("*");
                } else {
                    if (j == 1 || j == i) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }

        sc.close();

	}

}
