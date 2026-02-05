package com.practice.work.nine;
// Mobile with attributes create brand, price display it. Two different object

class Person {
	String name;
	String city;
	int age;
	
	void personDetails() {
		System.out.println("Name is : " + name );
		System.out.println("City is : " + city );
		System.out.println("Age is : " + age );
		System.out.println("----------------------" );
	}
}
public class TaskTen {

	public static void main(String[] args) {
		
		Person personData = new Person();
		Person personData1 = new Person();
	
		personData.name = "Yuvaraj";
		personData.age = 34;
		personData.city = "Chennai";
		personData.personDetails();
		
		personData1.name = "Raj";
		personData1.age = 43;
		personData1.city = "Kanchipuram";
		personData1.personDetails();
	}

}
