package com.practice.work.seven;
/**
 * Find the average of elements in double array
 */
public class TaskSeven {

	public static void main(String[] args) {
		
		double[] arr = {15.5, 18.0, 25.5, 100.0};
		double sum = 0;
		
		for(double ele: arr) {
			sum = sum + ele;
		}
		double avg = sum/arr.length;
		System.out.println("Average is " + avg);
	}

}
