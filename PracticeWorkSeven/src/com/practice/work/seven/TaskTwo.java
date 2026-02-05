package com.practice.work.seven;
/**
 * Calculate the sum of  elements of an integer in an array
 */
public class TaskTwo {

	public static void main(String[] args) {
		int[] arr = { 1, 4 , 5, 1};
		int sum = 0;
		
		for(int ele: arr) {
			sum = sum + ele;
		}
		System.out.println("sum of elements is: " + sum);

	}

}
