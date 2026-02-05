package com.practice.work.seven;
/**
 * count a number of occurrence of specific elements in an array
 */
public class TaskNine {

	public static void main(String[] args) {
		 int[] arr = {10, 20, 10, 30, 10, 40, 20};
		 int a = 20;
		 int count = 0;
		 
		 for(int ele: arr) {
			 if(ele == a) {
				 count++;
			 }
		 }
		 System.out.println(a + " occurs " + count + " times in the array.");

	}

}
