package com.practice.work.seven;
/**
 * Print numbers from 1 to 20, but skip the multiple of 3 using continue
 */
public class TaskTwo {

	public static void main(String[] args) {
		 for (int i = 1; i <= 20; i++) {
	            if (i % 3 == 0) {
	                continue; 
	            }
	            System.out.println(i);
	        }

	}

}
