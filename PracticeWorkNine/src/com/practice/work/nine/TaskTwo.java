package com.practice.work.nine;

class Car {
	String brand;
	String model;
	int price;
	
	void carDetails() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Price: " + price);
		System.out.println("------------------");
	}
	
}

public class TaskTwo {
	public static void main(String[] args) {
		Car car1 = new Car();
		car1.brand = "TATA";
		car1.model = "2026";
		car1.price = 700000;
		
		Car car2 = new Car();
		car2.brand = "BMW";
		car2.model = "2027";
		car2.price = 8500000;
		
		car1.carDetails();
		car2.carDetails();
	}

}
