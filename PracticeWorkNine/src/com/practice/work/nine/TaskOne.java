package com.practice.work.nine;
/**
 * Student Class with name and age
 */

class Student {
	String name;
	int age;
	
	void showDetails() {
		System.out.println("name : " + name + " age : " + age);			
		}
}

public class TaskOne {

	public static void main(String[] args) {
		
		Student data = new Student();
		
		data.name = "Yuvaraj";
		data.age = 34;
		
		data.showDetails();
		
	}

}
