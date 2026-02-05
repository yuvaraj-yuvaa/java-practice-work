package com.task.one;
import java.util.Scanner;

// calculate simple interest.

public class TaskNine {

	public static void main(String[] args) {
		
Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter principal: ");
		double principal = sc.nextInt();
		System.out.println("Enter rate: ");
		double rate = sc.nextInt();
		System.out.println("Enter time: ");
		double time = sc.nextInt();
		
		double simpleIntrest = (principal * rate * time)/100;
		
		System.out.println("Simple intrest is : " + simpleIntrest);
		sc.close();
	}

}
