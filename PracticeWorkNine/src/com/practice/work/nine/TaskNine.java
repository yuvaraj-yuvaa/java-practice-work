package com.practice.work.nine;
/**
 * Mobile with attributes create brand, price display it. Two different object
 */

class Mobile {
	String brand;
	double price;
	void mobileDetails() {
		System.out.println("Mobile brand is : " + brand );
		System.out.println("Price is : " + price );
		System.out.println("----------------------" );
	}
}

public class TaskNine {

	public static void main(String[] args) {
		
		Mobile mobileData1 = new Mobile();
		Mobile mobileData2 = new Mobile();
		
		mobileData1.brand = "Mi";
		mobileData1.price = 15000.99;
		
		mobileData2.brand = "Samsumg";
		mobileData2.price = 19999.89;
		
		mobileData1.mobileDetails();
		mobileData2.mobileDetails();
		
	}

}
