package com.practice.work.nine;
// Class teacher with a method to set teacher details, and another method to display them

class Teacher {
	String name = "Yuvaraj";
	String qualification = "MCA";
	String subject = "Digital";
	int experience = 8;
	
	void displayeDetails() {
		System.out.println("Name: " + name );
		System.out.println("Qualification: " + qualification );
		System.out.println("Subject : " + subject );
		System.out.println("Experience : " + experience );
		System.out.println("----------------------" );
	}
}

public class TaskTwelve {

	public static void main(String[] args) {

		Teacher teacherDetails = new Teacher();
		teacherDetails.name = "Raj";
		
		teacherDetails.displayeDetails();

		

	}

}
