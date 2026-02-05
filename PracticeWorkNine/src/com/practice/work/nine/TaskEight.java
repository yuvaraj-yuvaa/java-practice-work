package com.practice.work.nine;
/**
 * 8.	Laptop with attributes create brand, ram and price display it.
 */

class Laptop {
	String brand;
	String ram;
	double price;
	
	void laptopDetails() {
		System.out.println("Brand is : " + brand );
		System.out.println("Ram is : " + ram );
		System.out.println("Price is : " + price );
		System.out.println("----------------------" );
	}
}

public class TaskEight {

	public static void main(String[] args) {
		
		Laptop laptopData = new Laptop();
		Laptop laptopData1 = new Laptop();
		
		laptopData.brand = "HP";
		laptopData.ram = "16GB";
		laptopData.price = 52750.89;
		
		laptopData1.brand = "DEL";
		laptopData1.ram = "8GB";
		laptopData1.price = 45620.50;
		
		laptopData.laptopDetails();
		laptopData1.laptopDetails();
		

	}

}
