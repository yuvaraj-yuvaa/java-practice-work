package com.practice.work.nine;
import java.util.Scanner;
/**
 * Rectangle with methods to calculate and display the area and perimeter
 */

class CalCulateRectangleArea {
	double length;
	double width;
	
	void calculateArea() {
		double resultOfArea = length * width;
		System.out.println("Area: " + resultOfArea);
		System.out.println("\n");
	}
	
	void calculatePerimeter() {
		double resultOfPerimeterArea = 2 * (length + width);
		System.out.println("Perimeter Area: " + resultOfPerimeterArea);
	}
}

public class TaskFOur {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		CalCulateRectangleArea rectArea = new CalCulateRectangleArea();
		
		System.out.println("Enter length: ");
		rectArea.length = sc.nextDouble();
		
		System.out.println("Enter width: ");
		rectArea.width = sc.nextDouble();
		
		rectArea.calculateArea();
		rectArea.calculatePerimeter();
		
		sc.close();
		
	}

}
