package com.practice.work.seven;
/**
 * Find largest element in an integer array
 */
public class TaskThree {

	public static void main(String[] args) {
		int[] arr = {20, 40, 70, 30, 100, 1, 17};
		
		int largestNum = arr[0];
		
		for(int ele: arr) {
			if(ele > largestNum) {
				largestNum = ele;
			}
		}
		System.out.println("Larest number is " + largestNum);

	}

}
