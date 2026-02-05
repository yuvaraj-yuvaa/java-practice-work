package com.practice.work.nine;
import java.util.Scanner;
/**
 * Circle with method calculateArea() that calculate using radius
 */

class Circle {
	double radius;
	
	void calculateArea() {
		double area = Math.PI * radius * radius;
		System.out.println("Area of the circle:: " + area);
	}
}

public class TaskSeven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Circle areaOfCircle = new Circle();
		
		System.out.println("Enter the area of circle : ");
		areaOfCircle.radius = sc.nextDouble();
		
		areaOfCircle.calculateArea();
		
		sc.close();

	}

}
