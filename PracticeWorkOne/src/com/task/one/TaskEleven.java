package com.task.one;
import java.util.Scanner;

// convert temperature from Celsius to Fahrenheit.

public class TaskEleven {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter temperature in Celsius: ");
		double celsius = sc.nextInt();
		
		double oneDegree = 9.0/5;
		
		double fahrenheit = ( celsius * oneDegree + 32);
		
		System.out.println("Temperature in fahrenheit is: "+ fahrenheit);
		sc.close();

	}

}
