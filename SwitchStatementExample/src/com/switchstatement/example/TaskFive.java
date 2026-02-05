package com.switchstatement.example;
import java.util.Scanner;

/**
 * Menu based restaurant order using switch in java 
 */

public class TaskFive {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1. Dosa       - Rs: 60");
        System.out.println("2. Pongal     - Rs: 50");
        System.out.println("3. Vada       - Rs: 10");
        System.out.println("4. Coffee     - Rs: 30");
        System.out.print("Enter your choice as number: ");

        int choice = sc.nextInt();
        int price = 0;

        switch (choice) {
            case 1:
                System.out.println("You ordered Dosa");
                price = 60;
                break;

            case 2:
                System.out.println("You ordered Pongal");
                price = 50;
                break;

            case 3:
                System.out.println("You ordered Vada");
                price = 10;
                break;

            case 4:
                System.out.println("You ordered Coffee");
                price = 30;
                break;

            default:
                System.out.println("Invalid choice!");
        }

        System.out.println("price is: Rs: " + price);
        sc.close();

	}

}
