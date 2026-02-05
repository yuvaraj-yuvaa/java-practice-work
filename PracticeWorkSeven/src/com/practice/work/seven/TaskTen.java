package com.practice.work.seven;
/**
 * print only positive numbers in an array
 */
public class TaskTen {

	public static void main(String[] args) {
		 int[] arr = {-10, 20, -88, 30, 123, 99, -54};
		 
		 for(int ele: arr) {
			 if(ele > 0) {
				 System.out.println(ele);
			 }
		 }

	}

}
