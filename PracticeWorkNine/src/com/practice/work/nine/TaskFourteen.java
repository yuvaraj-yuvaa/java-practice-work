package com.practice.work.nine;
//StudentMarks that calculate avg and total of 3 subjects

class StudentData {
	int chemistry;
	int maths;
	int physics;
	int total;
	double average;
	
	
	void studentmarks() {
		total = chemistry + maths + physics;
		average = total/3.0;
		System.out.println("Total: " + total);
		System.out.println("Average: " + average);
		
	}
}

public class TaskFourteen {

	public static void main(String[] args) {
		StudentData student = new StudentData();
		student.chemistry = 70;
		student.maths = 75;
		student.physics = 68;
		student.studentmarks();

	}

}
