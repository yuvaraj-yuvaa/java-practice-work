package com.task.one;
import java.util.Scanner;

// take name and marks of a student and display them

public class TaskFourteen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter your mark: ");
		int mark = sc.nextInt();
		sc.nextLine();
		
		System.out.println("name is : " + name );
		System.out.println("mark is : " + mark );
		sc.close();

	}

}
