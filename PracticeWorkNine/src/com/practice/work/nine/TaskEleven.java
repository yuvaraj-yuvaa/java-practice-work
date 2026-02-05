package com.practice.work.nine;

class Calculator {
	int a;
	int b;
	
	void performCalOperation() {
		System.out.println("Addition: " + (a + b) );
		System.out.println("Subtraction: " + (a - b) );
		System.out.println("Multiplication : " + (a * b) );
		System.out.println("Division : " + (a / b) );
		System.out.println("----------------------" );
	}
}

public class TaskEleven {
	public static void main(String[] args) {
		Calculator cal = new Calculator();
		cal.a = 10;
		cal.b = 5;
		cal.performCalOperation();

	}

}
