package com.task.one;
import java.util.Scanner;

//calculate the area of a rectangle

public class TaskSix {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter length of rectangle: ");
		int length = sc.nextInt();
		System.out.println("Enter breath of  rectangle: ");
		int breath = sc.nextInt();
		
		int area = length * breath;
		
		System.out.println("Enter area of  rectangle: " + area);
		sc.close();
		
		
	}

}
