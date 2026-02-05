package com.practice.work.seven;
/**
 * Count number of even numbers in an integer array
 */

public class TaskFour {

	public static void main(String[] args) {
		
		int[] arr = {201, 40, 70, 30, 105, 1, 17};
		int count = 0;
		
		for(int ele: arr) {
			if(ele % 2 == 0) {
				count = count + 1;
			}
		}
		System.out.println("number of even number is : " + count);
	}

}
