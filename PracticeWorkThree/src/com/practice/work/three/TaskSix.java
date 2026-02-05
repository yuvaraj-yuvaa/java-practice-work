package com.practice.work.three;
import java.util.Scanner;

/**
 * Check person has voter ID and eligible for vote
 */
public class TaskSix {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Do you have voter id Yes/No :");
		String hasVoterId = sc.nextLine().toLowerCase();
		
		System.out.println("Enter your Age :");
		int age = sc.nextInt();
		
		
		if(hasVoterId.equals("yes")) {
			if(age >= 18) {
				System.out.println("Eligible for vote");
			} else {
				System.out.println("Not Eligible for vote");
			}
		} else if(hasVoterId.equals("no")) {
			System.out.println("Invalid user");
		} else {
			System.out.println("Invalid input");
		}
		sc.close();

	}

}
