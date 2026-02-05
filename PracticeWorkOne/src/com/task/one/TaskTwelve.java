package com.task.one;
import java.util.Scanner;

// print the ASCII value of a character

public class TaskTwelve {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter character: ");
		char data = sc.next().charAt(0);
		
		int acciiValue =  (int) data;
		
		System.out.println(data + " ASCII value is : " + acciiValue);
		sc.close();

	}

}
