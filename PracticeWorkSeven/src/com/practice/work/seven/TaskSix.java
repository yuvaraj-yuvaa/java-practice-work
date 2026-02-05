package com.practice.work.seven;
/**
 * Concatenate all the string in an array
 */

public class TaskSix {

	public static void main(String[] args) {
		String[] arr = {"name", " ", "is", " ", "Yuvaraj"};
		
		String concatData = "";
		
		for(String ele: arr) {
			concatData = concatData + ele;
		}
		System.out.println(concatData);
	}

}
