package com.practice.work.five;

import java.util.Scanner;

public class TaskThirteen {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        
        for (int i = 1; i <= number; i++) {
            for (int s = 1; s < i; s++) {
                System.out.print(" ");
            }
            int starsInRow = 2 * (number - i) + 1;
            for (int j = 1; j <= starsInRow; j++) {
                if (j == 1 || j == starsInRow || i == 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


        for (int i = number - 1; i >= 1; i--) {

            for (int s = 1; s < i; s++) {
                System.out.print(" ");
            }
            int starsInRow = 2 * (number - i) + 1;
            for (int j = 1; j <= starsInRow; j++) {
                if (j == 1 || j == starsInRow || i == 1) {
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
